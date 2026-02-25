<%@ page language="java" contentType="text/html; charset=UTF-8"	pageEncoding="UTF-8"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<!DOCTYPE html>
<html>
	<head>
	<title>${agent.agentId > 0 ? 'Update Agent' : 'Agent Registration'}</title>
	<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
	<link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css">
	
		<style>
			body {
				background-color: #f0f2f5;
				font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
			}
			
			.card {
				border: none;
				border-radius: 12px;
				box-shadow: 0 10px 30px rgba(0, 0, 0, 0.1);
				background: #ffffff;
			}
			
			.form-label {
				color: #495057;
				font-size: 0.9rem;
				margin-bottom: 5px;
			}
			
			.input-group-text {
				background-color: #f8f9fa;
				border-right: none;
				color: #0d6efd;
			}
			
			.form-control {
				border-left: none;
				font-size: 0.95rem;
			}
			
			.form-control:focus {
				border-color: #dee2e6;
				box-shadow: none;
				border-left: none;
			}
			
			.btn-primary {
				padding: 12px;
				font-weight: 600;
				border-radius: 8px;
				transition: 0.3s;
			}
			
			.error-msg {
				color: #dc3545;
				font-size: 0.8rem;
				font-weight: 500;
				margin-top: 4px;
				display: block;
			}
			
			.header-section {
				border-bottom: 2px solid #e9ecef;
				margin-bottom: 25px;
				padding-bottom: 15px;
			}
		</style>
	</head>
	<body>
		<jsp:include page="/WEB-INF/jsp/header.jsp" />
	
		<div class="container mt-5 mb-5">
			<div class="row justify-content-center">
				<div class="col-md-5">
					<div class="card p-4">
						<div class="header-section text-center">
							<h3 class="fw-bold text-dark">
								<i
									class="fas ${agent.agentId > 0 ? 'fa-user-edit' : 'fa-user-plus'} text-primary me-2"></i>
								${agent.agentId > 0 ? 'Update Agent' : 'New Agent'}
							</h3>
							<p class="text-muted small">Please fill in the agent details below</p>
						</div>
	
						<form:form   action="registerAgent.htm"  commandName="agent" method="POST">
							<%-- Hidden field for ID (Important for Update) --%>
							<form:hidden path="agentId" />
	
							<div class="mb-3">
								<label class="form-label fw-bold"><span class="text-danger">*</span> Full Name</label>
								<div class="input-group">
									<span class="input-group-text"><i class="fas fa-user"></i></span>
									<form:input path="agentName" cssClass="form-control" />
								</div>
								<form:errors path="agentName" cssClass="error-msg" />
							</div>
	
							<div class="mb-3">
								<label class="form-label fw-bold"><span
									class="text-danger">*</span> Contact Number</label>
								<div class="input-group">
									<span class="input-group-text"><i class="fas fa-phone"></i></span>
									<form:input path="contactNumber" cssClass="form-control" />
								</div>
								<form:errors path="contactNumber" cssClass="error-msg" />
							</div>
	
							<div class="mb-3">
								<label class="form-label fw-bold"><span
									class="text-danger">*</span>Email Address</label>
								<div class="input-group">
									<span class="input-group-text"><i class="fas fa-envelope"></i></span>
									<form:input path="email" cssClass="form-control" />
								</div>
								<form:errors path="email" cssClass="error-msg" />
							</div>
	
							<div class="d-grid gap-2 mt-4">
								<button type="submit" class="btn btn-primary shadow-sm">
									<i class="fas fa-check-circle me-1"></i> ${agent.agentId > 0 ? 'Update Agent' : 'Register Agent'}
								</button>
								<a href="viewAgents.htm"
									class="btn btn-link text-decoration-none text-muted btn-sm">
									<i class="fas fa-arrow-left me-1"></i> Back to Agent List
								</a>
							</div>
						</form:form>
					</div>
				</div>
			</div>
		</div>
	
		<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
	</body>
</html>