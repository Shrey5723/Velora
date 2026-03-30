const apiBase = '/api';

// Tab Switching Logic
function switchMainTab(tabId) {
    document.querySelectorAll('.nav-btn').forEach(btn => btn.classList.remove('active'));
    document.querySelectorAll('.main-tab').forEach(tab => {
        tab.style.display = 'none';
        tab.classList.remove('active');
    });

    document.querySelector(`[onclick="switchMainTab('${tabId}')"]`).classList.add('active');
    const activeTab = document.getElementById(tabId);
    activeTab.style.display = 'flex';
    activeTab.classList.add('active');
}

function switchSubTab(tabId) {
    // Determine context based on tab prefix
    const context = tabId.startsWith('r-') ? 'rider-dash' : 'driver-dash';
    
    document.querySelectorAll(`#${context} .tab-btn`).forEach(btn => btn.classList.remove('active'));
    document.querySelectorAll(`#${context} .tab-content`).forEach(content => content.classList.remove('active'));

    document.querySelector(`#${context} [onclick="switchSubTab('${tabId}')"]`).classList.add('active');
    document.getElementById(`tab-${tabId}`).classList.add('active');
}

// Show Status Notification
function showStatus(message, type = 'success') {
    const statusBox = document.getElementById('statusMessage');
    statusBox.textContent = message;
    statusBox.style.display = 'block';
    
    if(type === 'error') {
        statusBox.style.borderLeftColor = '#ef4444';
        statusBox.style.backgroundColor = '#fef2f2';
    } else {
        statusBox.style.borderLeftColor = 'var(--accent-teal)';
        statusBox.style.backgroundColor = 'var(--bg-card)';
    }

    setTimeout(() => {
        statusBox.style.display = 'none';
    }, 4000);
}

// Fetch System Data
async function fetchSystemData() {
    try {
        const res = await fetch(`${apiBase}/system/data`);
        const data = await res.json();
        updateDashboard(data);
    } catch (e) {
        console.error('Failed to fetch data', e);
    }
}

function updateDashboard(data) {
    document.getElementById('nav-stats').textContent = `Active Rides: ${data.activeRides.length}`;
    document.getElementById('driverCount').textContent = `${data.drivers.length} total`;
    document.getElementById('riderCount').textContent = `${data.riders.length} total`;

    // Render Drivers Table
    const driverTbody = document.querySelector('#driversTable tbody');
    driverTbody.innerHTML = '';
    data.drivers.forEach(d => {
        const statusBadge = d.available ? 
            `<span class="badge badge-status badge-ok">Online</span>` : 
            `<span class="badge badge-status badge-busy">Busy/Offline</span>`;
            
        driverTbody.innerHTML += `
            <tr>
                <td><strong>#${d.id}</strong></td>
                <td>${d.name}</td>
                <td><span style="font-family: monospace; background:#f1f5f9; padding:2px 6px; border-radius:4px;">${d.vehicleNumber}</span></td>
                <td>${d.rating.toFixed(2)} &#9733;</td>
                <td>\u20b9${(d.earnings || 0).toFixed(2)}</td>
                <td>${statusBadge}</td>
            </tr>
        `;
    });

    // Render Riders Table
    const riderTbody = document.querySelector('#ridersTable tbody');
    riderTbody.innerHTML = '';
    data.riders.forEach(r => {
        riderTbody.innerHTML += `
            <tr>
                <td><strong>#${r.id}</strong></td>
                <td>${r.name}</td>
                <td>\u20b9${(r.walletBalance || 0).toFixed(2)}</td>
                <td>${r.currentRideID === 0 ? '-' : `Ride #${r.currentRideID}`}</td>
            </tr>
        `;
    });

    // Render Pending Rides — Rider Portal (with Cancel buttons)
    const pendingHtmlRider = data.pendingRides.map(pr => `
        <tr>
            <td><strong>#${pr.rideId}</strong></td>
            <td>Rider <strong>#${pr.rider.id}</strong></td>
            <td>${pr.distance.toFixed(1)} km</td>
            <td>${pr.rideType}</td>
            <td>\u20b9${pr.fare.toFixed(2)}</td>
            <td><span class="badge badge-gold">Pending</span></td>
            <td><button class="btn-cancel-inline" onclick="quickCancelRide(${pr.rideId})">✕ Cancel</button></td>
        </tr>
    `).join('');
    
    document.querySelector('#pendingTableRider tbody').innerHTML = pendingHtmlRider || `<tr><td colspan="6" style="text-align:center; color:#94a3b8;">No pending requests</td></tr>`;

    // Render Pending Rides — Driver Portal (no cancel for drivers)
    const pendingHtmlDriver = data.pendingRides.map(pr => `
        <tr>
            <td><strong>#${pr.rideId}</strong></td>
            <td>Rider <strong>#${pr.rider.id}</strong></td>
            <td>${pr.distance.toFixed(1)} km</td>
            <td>${pr.rideType}</td>
            <td>\u20b9${pr.fare.toFixed(2)}</td>
            <td><span class="badge badge-gold">Pending</span></td>
        </tr>
    `).join('');

    document.querySelector('#pendingTableDriver tbody').innerHTML = pendingHtmlDriver || `<tr><td colspan="5" style="text-align:center; color:#94a3b8;">No available requests</td></tr>`;
    
    document.getElementById('pendingCount').textContent = data.pendingRides.length;

    // Render Active Rides (Driver Dashboard)
    const activeHtml = data.activeRides.map(ar => `
        <tr>
            <td><strong>#${ar.rideId}</strong></td>
            <td>Rider #${ar.rider.id}</td>
            <td>Driver #${ar.driver.id}</td>
            <td><span class="badge badge-teal">${ar.status}</span></td>
        </tr>
    `).join('');
    
    document.querySelector('#activeTableDriver tbody').innerHTML = activeHtml || `<tr><td colspan="4" style="text-align:center; color:#94a3b8;">No active rides</td></tr>`;

    // Render Cancelable Rides list in Cancel tab
    const allCancelable = [...data.pendingRides, ...data.activeRides.filter(ar => ar.status !== 'ONGOING')];
    const cancelableListEl = document.getElementById('cancelableRidesList');
    if (allCancelable.length > 0) {
        cancelableListEl.innerHTML = allCancelable.map(r => `
            <div class="cancelable-ride-card">
                <div class="cancelable-ride-info">
                    <span class="ride-id">Ride #${r.rideId}</span>
                    <span class="ride-meta">${r.rideType} • ₹${r.fare.toFixed(2)} • ${r.status || 'REQUESTED'}</span>
                </div>
                <button class="btn-cancel-inline" onclick="quickCancelRide(${r.rideId})">Cancel</button>
            </div>
        `).join('');
    } else {
        cancelableListEl.innerHTML = `<p class="empty-state">No active or pending rides to cancel.</p>`;
    }
}

// API Interactions
async function sendPost(url, payload) {
    const response = await fetch(`${apiBase}${url}`, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(payload)
    });
    const result = await response.json();
    return { ok: response.ok, result };
}

async function requestRide(e) {
    e.preventDefault();
    const riderId = document.getElementById('reqRiderId').value;
    const distance = document.getElementById('reqDistance').value;
    const rideType = document.getElementById('reqRideType').value;

    const { ok, result } = await sendPost('/ride/request', { riderId, distance, rideType });
    if (ok) {
        showStatus(`Ride Request #${result.rideId} created. Waiting for driver.`);
        document.getElementById('requestForm').reset();
        fetchSystemData();
    } else {
        showStatus(result.error || 'Failed to request ride', 'error');
    }
}

async function cancelRide(e) {
    e.preventDefault();
    const rideId = document.getElementById('cancelRideId').value;

    const { ok, result } = await sendPost('/ride/cancel', { rideId });
    if (ok) {
        showStatus(`Ride #${rideId} cancelled successfully.`);
        document.getElementById('cancelForm').reset();
        fetchSystemData();
    } else {
        showStatus(result.error || 'Failed to cancel ride', 'error');
    }
}

async function quickCancelRide(rideId) {
    if (!confirm(`Are you sure you want to cancel Ride #${rideId}?`)) return;
    
    const { ok, result } = await sendPost('/ride/cancel', { rideId: rideId.toString() });
    if (ok) {
        showStatus(`Ride #${rideId} cancelled successfully.`);
        fetchSystemData();
    } else {
        showStatus(result.error || 'Failed to cancel ride', 'error');
    }
}

async function acceptRide(e) {
    e.preventDefault();
    const driverId = document.getElementById('accDriverId').value;
    const rideId = document.getElementById('accRideId').value;

    const { ok, result } = await sendPost('/ride/accept', { driverId, rideId });
    if (ok) {
        showStatus(`Accepted Ride #${rideId}. Status is now ACCEPTED.`);
        document.getElementById('acceptForm').reset();
        fetchSystemData();
    } else {
        showStatus(result.error || 'Failed to accept ride', 'error');
    }
}

async function startRide(e) {
    e.preventDefault();
    const rideId = document.getElementById('startRideId').value;

    const { ok, result } = await sendPost('/ride/start', { rideId });
    if (ok) {
        showStatus(`Ride #${rideId} is now ONGOING.`);
        document.getElementById('startForm').reset();
        fetchSystemData();
    } else {
        showStatus(result.error || 'Failed to start ride', 'error');
    }
}

async function completeRide(e) {
    e.preventDefault();
    const rideId = document.getElementById('compRideId').value;
    const rating = document.getElementById('compRating').value;

    const { ok, result } = await sendPost('/ride/complete', { rideId, rating });
    if (ok) {
        showStatus(`Ride #${rideId} completed successfully. Fare collected.`);
        document.getElementById('completeForm').reset();
        fetchSystemData();
    } else {
        showStatus(result.error || 'Failed to complete ride', 'error');
    }
}

async function addFunds(e) {
    e.preventDefault();
    const riderId = document.getElementById('fundRiderId').value;
    const amount = document.getElementById('fundAmount').value;

    const { ok, result } = await sendPost('/rider/fund', { riderId, amount });
    if (ok) {
        showStatus(result.message);
        document.getElementById('fundForm').reset();
        fetchSystemData();
    } else {
        showStatus(result.error || 'Failed to add funds', 'error');
    }
}

async function toggleAvailability(e) {
    e.preventDefault();
    const driverId = document.getElementById('toggDriverId').value;

    const { ok, result } = await sendPost('/driver/toggle', { driverId });
    if (ok) {
        showStatus(result.message);
        e.target.reset();
        fetchSystemData();
    } else {
        showStatus(result.error || 'Failed to toggle status', 'error');
    }
}

async function registerDriver(e) {
    e.preventDefault();
    const id = document.getElementById('dId').value;
    const name = document.getElementById('dName').value;
    const vehicleNumber = document.getElementById('dVehicle').value;

    const { ok, result } = await sendPost('/register/driver', { id, name, vehicleNumber });
    if (ok) {
        showStatus('Driver registered!');
        document.getElementById('driverForm').reset();
        fetchSystemData();
    } else {
        showStatus(result.error || 'Registration failed', 'error');
    }
}

async function registerRider(e) {
    e.preventDefault();
    const id = document.getElementById('rId').value;
    const name = document.getElementById('rName').value;
    const isPremium = document.getElementById('rPremium').checked.toString();

    const { ok, result } = await sendPost('/register/rider', { id, name, isPremium });
    if (ok) {
        showStatus('Rider registered!');
        document.getElementById('riderForm').reset();
        fetchSystemData();
    } else {
        showStatus(result.error || 'Registration failed', 'error');
    }
}

// Initialize Polling
window.onload = () => {
    fetchSystemData();
    // Poll every 3 seconds for live updates (e.g. pending requests appearing for drivers)
    setInterval(fetchSystemData, 3000);
};
