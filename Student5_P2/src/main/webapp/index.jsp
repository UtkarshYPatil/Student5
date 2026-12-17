<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Student Registration</title>
    <link rel="stylesheet" href="style.css">
</head>
<body>
<div class="page">
    <h1>Student Registration</h1>
    <form class="box" action="register" method="post">
        <label>Roll No <input type="text" name="rollNo" required></label>
        <label>Name <input type="text" name="name" required></label>
        <label>Gender
            <select name="gender" required>
                <option value="">-- Select --</option>
                <option>Male</option>
                <option>Female</option>
                <option>Other</option>
            </select>
        </label>
        <label>Course
            <select name="course" required>
                <option value="">-- Select --</option>
                <option>BCA</option>
                <option>BSc CS</option>
                <option>BTech</option>
                <option>MCA</option>
            </select>
        </label>
        <label>Semester <input type="number" name="semester" min="1" max="8" required></label>
        <label>Email <input type="email" name="email" required></label>
        <label>City <input type="text" name="city" required></label>
        <button type="submit">Register</button>
    </form>
</div>
</body>
</html>
