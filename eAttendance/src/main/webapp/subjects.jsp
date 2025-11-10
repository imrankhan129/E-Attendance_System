<%@page import="com.attendance.system.model.Course"%>
<%@page import="com.attendance.system.model.Semester"%>
<%@page import="com.attendance.system.model.Subject"%>
<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <title>eAttendance | Manage Subjects</title>
    <jsp:include page="components/head-imports.jsp"></jsp:include>
</head>

<body id="page-top">
    <!-- Page Wrapper -->
    <div id="wrapper">
        <!-- Sidebar -->
        <jsp:include page="components/sidebar.jsp"></jsp:include>

        <!-- Content Wrapper -->
        <div id="content-wrapper" class="d-flex flex-column">
            <!-- Main Content -->
            <div id="content">
                <!-- Topbar -->
                <jsp:include page="components/topbar.jsp"></jsp:include>

                <!-- Begin Page Content -->
                <div class="container-fluid">

                    <!-- Add Subject Section -->
                    <div class="row">
                        <h1 class="h3 mb-4 text-gray-800">Add Subject</h1>
                        <div class="col-md-6">
                            <div class="p-5">
                                <form class="user" id="addSubject" method="post">
                                    <!-- Subject Name -->
                                    <div class="form-group">
                                        <input type="text" class="form-control form-control-user"
                                            id="subjectName" name="subjectName"
                                            placeholder="Enter Subject Name" required />
                                    </div>

                                    <!-- Select Course -->
                                    <div class="form-group">
                                        <select name="courseId" id="courseId"
                                            class="form-control custom-select" required>
                                            <option value="">Select Course</option>
                                            <%
                                            List<Course> courses = (List<Course>) request.getAttribute("courseList");
                                            if (courses != null) {
                                                for (Course course : courses) {
                                            %>
                                            <option value="<%=course.getCourseId()%>"><%=course.getCourseName()%></option>
                                            <%
                                                }
                                            }
                                            %>
                                        </select>
                                    </div>

                                    <!-- Select Semester -->
                                    <div class="form-group">
                                        <select name="semesterId" id="semesterId"
                                            class="form-control custom-select" required>
                                            <option value="">Select Semester</option>
                                            <%
                                            List<Semester> semesters = (List<Semester>) request.getAttribute("semesterList");
                                            if (semesters != null) {
                                                for (Semester sem : semesters) {
                                            %>
                                            <option value="<%=sem.getSemesterId()%>"><%=sem.getSemesterName()%></option>
                                            <%
                                                }
                                            }
                                            %>
                                        </select>
                                    </div>

                                    <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}" />
                                    <div id="subjectResponse" class="mt-2 mb-2"></div>

                                    <button type="submit"
                                        class="btn btn-primary btn-user btn-block">Add Subject</button>
                                </form>
                            </div>
                        </div>
                    </div>

                    <hr />

                    <!-- Available Subjects -->
                    <div class="row">
                        <h1 class="h3 mb-4 text-gray-800">Available Subjects</h1>
                        <div class="col-md-12">
                            <div class="p-5">
                                <div class="table-responsive">
                                    <table class="table table-bordered" id="dataTable" width="100%" cellspacing="0">
                                        <thead>
                                            <tr>
                                                <th>Subject Id</th>
                                                <th>Subject Name</th>
                                                <th>Course</th>
                                                <th>Semester</th>
                                                <th>Edit</th>
                                                <th>Delete</th>
                                            </tr>
                                        </thead>
                                        <tbody>
                                            <%
                                            List<Subject> subjects = (List<Subject>) request.getAttribute("subjectList");
                                            if (subjects != null) {
                                                for (Subject sub : subjects) {
                                            %>
                                            <tr>
                                                <td><%=sub.getSubjectId()%></td>
                                                <td><%=sub.getSubjectName()%></td>
                                                <td><%=sub.getCourse() != null ? sub.getCourse().getCourseName() : "N/A"%></td>
                                                <td><%=sub.getSemester() != null ? sub.getSemester().getSemesterName() : "N/A"%></td>
                                                <td>
                                                    <button type="button" class="btn btn-warning updSubject"
                                                        data-sid="<%=sub.getSubjectId()%>" data-toggle="modal"
                                                        data-target="#editSubject">
                                                        <i class="fas fa-edit"></i>
                                                    </button>
                                                </td>
                                                <td>
                                                    <button type="button" class="btn btn-danger delSubject"
                                                        data-csrf="${_csrf.token}" data-sid="<%=sub.getSubjectId()%>">
                                                        <i class="fas fa-trash"></i>
                                                    </button>
                                                </td>
                                            </tr>
                                            <%
                                                }
                                            }
                                            %>
                                        </tbody>
                                    </table>
                                </div>
                            </div>
                        </div>
                    </div>

                </div>
                <!-- /.container-fluid -->
            </div>

            <!-- Footer -->
            <jsp:include page="components/footer.jsp"></jsp:include>
        </div>
    </div>

    <!-- Scroll to Top Button-->
    <a class="scroll-to-top rounded" href="#page-top">
        <i class="fas fa-angle-up"></i>
    </a>

    <jsp:include page="components/models.jsp"></jsp:include>
    <jsp:include page="components/js-imports.jsp"></jsp:include>

    <!-- ✅ JavaScript -->
    <script type="text/javascript">
        $(document).ready(function() {
            $("#side-subjects").addClass("active");

            // ===================== ADD SUBJECT =====================
            $("#addSubject").on("submit", function(e) {
                e.preventDefault();

                $.ajax({
                    url: "subjects/add",
                    type: "POST",
                    data: $(this).serialize(),
                    success: function(response) {
                        $("#subjectResponse").html(response);
                        setTimeout(() => location.reload(), 1000);
                    },
                    error: function(xhr) {
                        $("#subjectResponse").html(
                            "<p class='text-danger'>Error: " + xhr.responseText + "</p>"
                        );
                    }
                });
            });

            // ===================== DELETE SUBJECT =====================
            $(document).on("click", ".delSubject", function() {
                const sid = $(this).data("sid");
                const csrf = $(this).data("csrf");

                if (confirm("Are you sure you want to delete this subject?")) {
                    const row = $(this).closest("tr");
                    $.ajax({
                        url: "subjects/delete/" + sid,
                        type: "DELETE",
                        headers: { "X-CSRF-TOKEN": csrf },
                        success: function(response) {
                            $("#subjectResponse").html(response);
                            row.fadeOut(500, function() {
                                row.remove();
                            });
                        },
                        error: function(xhr) {
                            $("#subjectResponse").html(
                                "<p class='text-danger'>Failed to delete subject. Please try again.</p>"
                            );
                        }
                    });
                }
            });
        });
    </script>
</body>
</html>
