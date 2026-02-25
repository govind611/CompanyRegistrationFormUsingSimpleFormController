<%@ page language="java" contentType="text/html; charset=UTF-8"	pageEncoding="UTF-8"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<!DOCTYPE html>
<html>
<head>
<title>Company Registration - Final Standard</title>
<link rel="stylesheet" type="text/css" href="<c:url value='/css/company.css' />">

</head>
<body>
	<jsp:include page="/WEB-INF/jsp/header.jsp" />

	<div class="form-container">
		<h2>Company Registration Form</h2>

		<%-- Error/Success Messages --%>
		<c:if test="${not empty message}">
			<div
				style="text-align: center; background-color: #f8d7da; color: #721c24; padding: 10px; border-radius: 4px; margin-bottom: 20px;">
				${message}
			</div>
		</c:if>

		<form:form method="POST" commandName="regForm" action="registerCompany.htm">

			<form:hidden path="company.companyId" />
			<h3>1. Business Details</h3>
			<table>
				<tr>
					<td>Company Name
						<span class="required-star">*</span>
					</td>
					<td>
					<form:input path="company.companyName" cssClass="input-field" />
						<form:errors path="company.companyName" cssClass="error-msg" />
					</td>

					<td>Registration / PAN No. <span class="required-star">*</span></td>
					<td><form:input path="company.registrationNo" cssClass="input-field" /> 
					<form:errors path="company.registrationNo" cssClass="error-msg" /></td>
				</tr>

				<tr>
					<td>Owner Name <span class="required-star">*</span></td>
					<td><form:input path="company.ownerName" cssClass="input-field" /> <form:errors path="company.ownerName" cssClass="error-msg" /></td>

					<td>Gender <span class="required-star">*</span></td>
					<td><form:select path="company.gender" cssClass="input-field">
							<form:option value="" label="-- Select Gender --" />
							<form:options items="${genderList}" itemValue="codeValue" itemLabel="codeDescription" />
						</form:select>
						<form:errors path="company.gender" cssClass="error-msg" />
					</td>
				</tr>
				<tr>
					<td>Email Address <span class="required-star">*</span></td>
					<td><form:input path="company.email" cssClass="input-field" />
						<form:errors path="company.email" cssClass="error-msg" /></td>
					<td>Contact Number <span class="required-star">*</span></td>
					<td>
						<form:input path="company.contactNumber" cssClass="input-field" />
						<form:errors path="company.contactNumber" cssClass="error-msg" />
					</td>
				</tr>
				<tr>
					<td>Select Managing Agent <span class="required-star">*</span></td>
					<td colspan="3">
						<form:select path="company.agentId" cssClass="input-field" cssStyle="width: 47.5%;">
							<form:option value="0" label="-- Select Agent --" />
							<form:options items="${agentList}" itemValue="agentId" itemLabel="agentName" />
						</form:select>
					<form:errors path="company.agentId" cssClass="error-msg" />
					</td>
				</tr>
			</table>

			<hr />

			<h3>2. Address Details</h3>
			<table>
				<tr>
					<td>Street Address <span class="required-star">*</span></td>
					<td colspan="3"><form:input path="address.streetAddress"
							cssClass="input-field" cssStyle="width: 97.5%;" /> <form:errors
							path="address.streetAddress" cssClass="error-msg" /></td>
				</tr>
				<tr>
					<td>Country <span class="required-star">*</span></td>
					<td><form:select path="address.country" id="countryId" onchange="updateStates();" cssClass="input-field">
							<form:option value="" label="-- Select Country --" />
							<form:options items="${countryList}" itemValue="codeValue" itemLabel="codeDescription" />
						</form:select>
						<form:errors path="address.country" cssClass="error-msg" />
					</td>
					<td>State <span class="required-star">*</span></td>
					<td><form:select path="address.state" id="stateId"
							onchange="updateCities();" cssClass="input-field">
							<form:option value="" label="-- Select State --" />
						</form:select> <form:errors path="address.state" cssClass="error-msg" /></td>
				</tr>
				<tr>
					<td>City <span class="required-star">*</span></td>
					<td><form:select path="address.city" id="cityId"
							cssClass="input-field">
							<form:option value="" label="-- Select City --" />
						</form:select> <form:errors path="address.city" cssClass="error-msg" /></td>
					<td>Pincode <span class="required-star">*</span></td>
					<td><form:input path="address.pincode" cssClass="input-field" />
						<form:errors path="address.pincode" cssClass="error-msg" /></td>
				</tr>
			</table>

			<div style="text-align: center; margin-top: 30px;">
				<input type="submit"
					value="${regForm.company.companyId > 0 ? 'Update Company' : 'Register Company'}"
					class="btn-submit" />
			</div>
		</form:form>
	</div>

	<script type="text/javascript">
	    // Cascading Data From Controller
	    var allStates = [
	        <c:forEach var="s" items="${allStates}" varStatus="status">
	            { val: "${s.codeValue}".trim(), text: "${s.codeDescription}", parent: "${s.parent}".trim() }<c:if test="${!status.last}">,</c:if>
	        </c:forEach>
	    ];
	
	    var allCities = [
	        <c:forEach var="c" items="${allCities}" varStatus="status">
	            { val: "${c.codeValue}".trim(), text: "${c.codeDescription}", parent: "${c.parent}".trim() }<c:if test="${!status.last}">,</c:if>
	        </c:forEach>
	    ];
	
	    function updateStates() {
	        var selectedCountry = document.getElementById("countryId").value.trim();
	        var stateDropdown = document.getElementById("stateId");
	        var cityDropdown = document.getElementById("cityId");
	
	        stateDropdown.options.length = 1; 
	        cityDropdown.options.length = 1;
	
	        allStates.forEach(function(state) {
	            if (state.parent === selectedCountry) {
	                stateDropdown.add(new Option(state.text, state.val));
	            }
	        });
	    }
	
	    function updateCities() {
	        var selectedState = document.getElementById("stateId").value.trim();
	        var cityDropdown = document.getElementById("cityId");
	        cityDropdown.options.length = 1; 
	
	        allCities.forEach(function(city) {
	            if (city.parent === selectedState) {
	                cityDropdown.add(new Option(city.text, city.val));
	            }
	        });
	    }
	
	    // Auto-fill dropdowns on validation failure (Reload)
	    window.onload = function() {
	        var savedCountry = "${regForm.address.country}";
	        if(savedCountry) {
	            updateStates();
	            document.getElementById("stateId").value = "${regForm.address.state}";
	            updateCities();
	            document.getElementById("cityId").value = "${regForm.address.city}";
	        }
	    };
	</script>
</body>
</html>