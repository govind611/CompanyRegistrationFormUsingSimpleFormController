<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
<link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css">

<nav class="navbar navbar-expand-lg navbar-dark bg-dark shadow-sm mb-4">
    <div class="container">
        <a class="navbar-brand fw-bold" href="#">
            <i class="fas fa-city me-2 text-info"></i>Enterprise System
        </a>
        
        <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav">
            <span class="navbar-toggler-icon"></span>
        </button>

        <div class="collapse navbar-collapse" id="navbarNav">
            <ul class="navbar-nav ms-auto align-items-center">
                
                <li class="nav-item dropdown me-3">
                    <a class="nav-link dropdown-toggle text-white" href="#" id="companyDrop" role="button" data-bs-toggle="dropdown">
                        <i class="fas fa-building me-1 text-warning"></i> Company
                    </a>
                    <ul class="dropdown-menu shadow">
                        <li><a class="dropdown-item" href="registerCompany.htm"><i class="fas fa-plus me-2"></i>Register Company</a></li>
                        <li><a class="dropdown-item" href="viewCompanies.htm"><i class="fas fa-table me-2"></i>View All Companies</a></li>
                    </ul>
                </li>

                <li class="nav-item dropdown me-3">
                    <a class="nav-link dropdown-toggle text-white" href="#" id="agentDrop" role="button" data-bs-toggle="dropdown">
                        <i class="fas fa-user-tie me-1 text-info"></i> Agent
                    </a>
                    <ul class="dropdown-menu shadow">
                        <li><a class="dropdown-item" href="registerAgent.htm"><i class="fas fa-user-plus me-2"></i>Add New Agent</a></li>
                        <li><a class="dropdown-item" href="viewAgents.htm"><i class="fas fa-users me-2"></i>View Agent List</a></li>
                    </ul>
                </li>

                <li class="nav-item">
                    <a class="btn btn-outline-light btn-sm px-3" href="index.jsp">
                        <i class="fas fa-home"></i> Home
                    </a>
                </li>
            </ul>
        </div>
    </div>
</nav>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>

<style>
    body { background-color: #f4f7f6; font-family: 'Segoe UI', sans-serif; }
    .navbar { border-bottom: 3px solid #0dcaf0; }
    .dropdown-item:hover { background-color: #0dcaf0; color: white; }
</style>