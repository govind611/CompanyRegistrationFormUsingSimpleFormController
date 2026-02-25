<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>All Registered Agents - Professional View</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css">
    
    <style>
        body { background-color: #eff2f5; font-size: 14px; font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; }
        
        .card { border: none; border-radius: 10px; box-shadow: 0 4px 15px rgba(0,0,0,0.05); }

        /* Table container - Scrolling ke liye */
        .table-container {
            max-height: 500px;
            overflow-y: auto;
            border: 1px solid #dee2e6;
            border-radius: 5px;
        }

        /* Sticky header - Scroll karne par uper rahega  */
        .table thead th {
            position: sticky;
            top: 0;
            background-color: #0d6efd !important; /* Agents ke liye blue color pro. lagega */
            color: white;
            z-index: 10;
            border: none;
            padding: 12px;
        }

        .table td { padding: 10px; border-bottom: 1px solid #f1f1f1; }
        
        /* Table ki width fix karna */
        .col-id { width: 80px; }
        .col-actions { width: 180px; }

        .btn-group .btn { padding: 4px 10px; font-size: 13px; }
        
        .agent-icon { width: 35px; height: 35px; background: #e9ecef; border-radius: 50%; display: inline-flex; align-items: center; justify-content: center; margin-right: 10px; color: #0d6efd; }
    </style>
</head>
<body>
    <jsp:include page="/WEB-INF/jsp/header.jsp" />

    <div class="container-fluid px-4 mt-4">
        <div class="card p-3">
            <div class="d-flex justify-content-between align-items-center mb-3 border-bottom pb-3">
                <h2 class="text-dark fw-bold m-0">
                    <i class="fas fa-user-tie text-primary me-2"></i>Registered Agents
                </h2>
                <a href="registerAgent.htm" class="btn btn-primary shadow-sm">
                    <i class="fas fa-user-plus me-1"></i> Add New Agent
                </a>
            </div>

            <c:if test="${not empty param.msg}">
                <div class="alert alert-success alert-dismissible fade show py-2" role="alert">
                    <i class="fas fa-check-circle me-2"></i> ${param.msg}
                    <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close" style="padding: 0.8rem;"></button>
                </div>
            </c:if>

            <div class="table-container">
                <table class="table table-hover align-middle m-0">
                    <thead>
                        <tr>
                            <th class="col-id">ID</th>
                            <th>Agent Name</th>
                            <th>Contact Details</th>
                            <th>Email Address</th>
                            <th class="text-center col-actions">Actions Management</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="agent" items="${agentList}">
                            <tr>
                                <td class="fw-bold text-muted">#${agent.agentId}</td>
                                <td>
                                    <div class="d-flex align-items-center">
                                        <div class="agent-icon"><i class="fas fa-user"></i></div>
                                        <span class="fw-bold">${agent.agentName}</span>
                                    </div>
                                </td>
                                <td>
                                    <span class="d-block"><i class="fas fa-phone-alt me-2 text-success small"></i>${agent.contactNumber}</span>
                                </td>
                                <td>
                                    <span class="text-primary"><i class="fas fa-envelope me-2 small"></i>${agent.email}</span>
                                </td>
                                <td class="text-center">
                                    <div class="btn-group">
                                        <a href="editAgent.htm?id=${agent.agentId}" class="btn btn-outline-primary" title="Edit Agent">
                                            <i class="fas fa-edit"></i> Edit
                                        </a>
                                        <a href="deleteAgent.htm?id=${agent.agentId}" 
                                           class="btn btn-outline-danger" onclick="return confirm('Attention: Do you really want to delete this agent?')"
                                           title="Delete Agent">
                                            <i class="fas fa-trash-alt"></i>
                                        </a>
                                    </div>
                                </td>
                            </tr>
                        </c:forEach>
                        
                        <%-- Agr list empty ho to --%>
                        <c:if test="${empty agentList}">
                            <tr>
                                <td colspan="5" class="text-center py-5 text-muted">
                                    <i class="fas fa-folder-open fa-3x mb-3"></i>
                                    <p>No agents found in the system.</p>
                                </td>
                            </tr>
                        </c:if>
                    </tbody>
                </table>
            </div>
        </div>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>