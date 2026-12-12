<%@page contentType="text/html" pageEncoding="UTF-8"%>

<%@page import="java.util.List"%>
<%@page import="com.real.entity.Student"%>

<%
    List<Student> students =
            (List<Student>) request.getAttribute("students");

    Student student =
            (Student) request.getAttribute("student");

    boolean editMode = student != null;
%>

<!DOCTYPE html>
<html>

<head>

    <%@include file="css_js/css_js.jsp" %>

    <meta charset="UTF-8">

    <title>CRUD USING J2EE</title>

</head>

<body>

    <!-- NAVBAR -->

    <nav class="navbar bg-primary">

        <div class="container-fluid">

            <a class="navbar-brand text-white fw-bold"
               href="student?action=list">

                CRUD USING J2EE

            </a>

        </div>

    </nav>


    <div class="container mt-4">

        <div class="row">


            <!-- STUDENT LIST -->

            <div class="col-md-8">

                <div class="d-flex justify-content-between
                            align-items-center
                            bg-primary text-white
                            p-2 mb-3">

                    <h3 class="m-0">

                        Student List

                    </h3>


                    <!-- ADD NEW STUDENT -->

                    <a href="student?action=list"
                       class="btn btn-success">

                        + Add New Student

                    </a>

                </div>


                <table class="table table-bordered
                               table-hover">

                    <thead class="table-dark">

                        <tr>

                            <th>ID</th>

                            <th>Name</th>

                            <th>Email</th>

                            <th>Course</th>

                            <th colspan="2"
                                class="text-center">

                                Action

                            </th>

                        </tr>

                    </thead>


                    <tbody>

                    <%
                        if (students != null
                                && !students.isEmpty()) {

                            for (Student s : students) {
                    %>

                        <tr>

                            <td>

                                <%= s.getId() %>

                            </td>

                            <td>

                                <%= s.getName() %>

                            </td>

                            <td>

                                <%= s.getEmail() %>

                            </td>

                            <td>

                                <%= s.getCourse() %>

                            </td>


                            <!-- EDIT BUTTON -->

                            <td>

                                <a href="student?action=edit&id=<%= s.getId() %>"
                                   class="btn btn-success btn-sm">

                                    Edit

                                </a>

                            </td>


                            <!-- DELETE BUTTON -->

                            <td>

                                <a href="student?action=delete&id=<%= s.getId() %>"
                                   class="btn btn-danger btn-sm"

                                   onclick="return confirm(
                                   'Are you sure you want to delete this student?')">

                                    Delete

                                </a>

                            </td>

                        </tr>


                    <%
                            }
                        } else {
                    %>

                        <tr>

                            <td colspan="6"
                                class="text-center">

                                No Student Found

                            </td>

                        </tr>

                    <%
                        }
                    %>

                    </tbody>

                </table>

            </div>



            <!-- ADD / UPDATE FORM -->

            <div class="col-md-4">


                <h3 class="bg-primary
                           text-white
                           text-center
                           p-2">

                    <%= editMode
                        ? "Update Student"
                        : "Add Student" %>

                </h3>


                <form action="student"
                      method="post">


                    <!-- ACTION -->

                    <input type="hidden"
                           name="action"

                           value="<%= editMode
                           ? "update"
                           : "add" %>">


                    <!-- ID -->

                    <%
                        if (editMode) {
                    %>

                    <input type="hidden"
                           name="id"
                           value="<%= student.getId() %>">

                    <%
                        }
                    %>


                    <!-- NAME -->

                    <div class="mb-3">

                        <label class="form-label fw-bold">

                            Name

                        </label>

                        <input type="text"
                               name="name"
                               class="form-control"

                               value="<%= editMode
                               ? student.getName()
                               : "" %>"

                               placeholder="Enter Name"

                               required>

                    </div>


                    <!-- EMAIL -->

                    <div class="mb-3">

                        <label class="form-label fw-bold">

                            Email

                        </label>

                        <input type="email"
                               name="email"
                               class="form-control"

                               value="<%= editMode
                               ? student.getEmail()
                               : "" %>"

                               placeholder="Enter Email"

                               required>

                    </div>


                    <!-- COURSE -->

                    <div class="mb-3">

                        <label class="form-label fw-bold">

                            Course

                        </label>

                        <input type="text"
                               name="course"
                               class="form-control"

                               value="<%= editMode
                               ? student.getCourse()
                               : "" %>"

                               placeholder="Enter Course"

                               required>

                    </div>


                    <!-- BUTTON -->

                    <div class="text-center">

                        <button type="submit"
                                class="btn btn-success">

                            <%= editMode
                            ? "Update Student"
                            : "Save Student" %>

                        </button>


                        <a href="student?action=list"
                           class="btn btn-secondary">

                            Cancel

                        </a>

                    </div>


                </form>

            </div>

        </div>

    </div>

</body>

</html>