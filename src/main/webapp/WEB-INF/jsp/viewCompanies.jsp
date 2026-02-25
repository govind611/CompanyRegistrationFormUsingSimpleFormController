<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Registered Companies - Professional View</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css">
    
    <style>
        body { background-color: #eff2f5; font-size: 14px; }
        
        /* कार्ड को कॉम्पैक्ट बनाया */
        .card { 
            border: none; 
            border-radius: 8px; 
            box-shadow: 0 2px 10px rgba(0,0,0,0.08); 
            margin-bottom: 20px;
        }

        /* टेबल की हाइट फिक्स करने के लिए - ताकि पूरा पेज स्क्रॉल न हो */
        .table-container {
            max-height: 450px; /* आप अपनी जरूरत के अनुसार कम-ज्यादा कर सकते हैं */
            overflow-y: auto;
        }

        /* स्टिकी हेडर (Sticky Header) - स्क्रॉल करने पर भी हेडर ऊपर रहेगा */
        .table thead th {
            position: sticky;
            top: 0;
            background-color: #28a745 !important;
            color: white;
            z-index: 10;
            font-weight: 600;
            padding: 10px;
        }

        .table td { padding: 8px 10px; border-bottom: 1px solid #eee; }
        
        .badge { font-weight: 500; padding: 5px 10px; }
        
        /* बटन ग्रुप को थोड़ा छोटा किया */
        .btn-group .btn { padding: 2px 8px; font-size: 12px; }
        
        h2 { font-size: 20px; margin: 0; }
    </style>
</head>
<body>
<jsp:include page="/WEB-INF/jsp/header.jsp" />

    <div class="container-fluid px-4 mt-3">
        <div class="card p-3">
            <div class="d-flex justify-content-between align-items-center border-bottom pb-2 mb-3">
                <h2 class="fw-bold text-dark"><i class="fas fa-list-ul text-success me-2"></i>Company Records</h2>
                <a href="registerCompany.htm" class="btn btn-success btn-sm"><i class="fas fa-plus-circle"></i> New Entry</a>
            </div>

            <c:if test="${not empty param.msg || not empty successMsg}">
                <div class="alert alert-success py-2 px-3 mb-3 d-flex align-items-center" role="alert">
                    <i class="fas fa-check-circle me-2"></i>
                    <div>${not empty param.msg ? param.msg : successMsg}</div>
                    <button type="button" class="btn-close ms-auto" data-bs-dismiss="alert" style="font-size: 10px;"></button>
                </div>
            </c:if>

            <div class="table-container">
                <table class="table table-sm table-hover">
                    <thead>
                        <tr>
                            <th width="80">ID</th>
                            <th>Company Name</th>
                            <th>Owner</th>
                            <th>Email</th>
                            <th width="100">Status</th>
                            <th width="150" class="text-center">Actions</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="comp" items="${list}">
                            <tr>
                                <td class="text-muted">#${comp.companyId}</td>
                                <td class="fw-bold">${comp.companyName}</td>
                                <td>${comp.ownerName}</td>
                                <td>${comp.email}</td>
                                <td>
                                    <span class="badge ${comp.status == 'A' ? 'bg-success' : 'bg-danger'}">
                                        ${comp.status == 'A' ? 'Active' : 'Inactive'}
                                    </span>
                                </td>
                                <td class="text-center">
                                    <div class="btn-group">
                                        <a href="registerCompany.htm?id=${comp.companyId}" class="btn btn-outline-primary" title="Edit">
                                            <i class="fas fa-edit"></i>
                                        </a>
                                        <a href="deleteCompany.htm?id=${comp.companyId}" class="btn btn-outline-danger" 
                                           onclick="return confirm('Confirm delete?')" title="Delete">
                                            <i class="fas fa-trash"></i>
                                        </a>
                                    </div>
                                </td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </div>
        </div>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>