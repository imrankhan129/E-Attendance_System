<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <title>eAttendance - Login</title>
    <jsp:include page="components/head-imports.jsp" />
</head>

<body class="bg-gradient-primary">

<div class="container">
    <div class="row justify-content-center">
        <div class="col-xl-10 col-lg-12 col-md-9">
            <div class="card o-hidden border-0 shadow-lg my-5">
                <div class="card-body p-0">
                    <div class="row">
                        <div class="col-lg-6 d-none d-lg-block bg-login-image"></div>
                        <div class="col-lg-6">
                            <div class="p-5">
                                <div class="text-center">
                                    <h1 class="h4 text-gray-900 mb-4">Welcome Back!</h1>
                                </div>

                                <!-- ✅ Spring Security handles form-based login -->
<form class="user" method="post" action="${pageContext.request.contextPath}/login">
    <div class="form-group">
        <input type="text" class="form-control form-control-user"
               name="username" placeholder="Enter Email Address..." required>
    </div>
    <div class="form-group">
        <input type="password" class="form-control form-control-user"
               name="password" placeholder="Password" required>
    </div>

    <!-- Optional: CSRF token support -->
    <c:if test="${_csrf != null}">
        <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}" />
    </c:if>

    <button type="submit" class="btn btn-primary btn-user btn-block">
        Login
    </button>

    <div class="mt-2 mb-2 text-center">
        <% if (request.getParameter("error") != null) { %>
            <p class="text-danger">❌ Invalid Username or Password!</p>
        <% } %>
    </div>
</form>


                                <div class="text-center mt-3">
                                    <a class="small" href="forgot-password.jsp">Forgot Password?</a>
                                </div>

                            </div>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </div>
</div>

<jsp:include page="components/js-imports.jsp" />

</body>
</html>
