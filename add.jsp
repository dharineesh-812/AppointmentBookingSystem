<!DOCTYPE html>
<html>
<head>
    <title>Add Appointment</title>
    <link rel="stylesheet" href="<%=request.getContextPath()%>/style.css">
</head>
<body>

<div class="container">
    <h2>Add Appointment</h2>

    <form action="<%=request.getContextPath()%>/addAppointment" method="post">
        
        <label>Patient Name</label>
        <input type="text" name="name" required>

        <label>Doctor</label>
        <input type="text" name="doctor" required>

        <label>Date</label>
        <input type="date" name="date" required>

        <label>Time</label>
        <input type="time" name="time" required>

        <button type="submit">Book Appointment</button>
    </form>

    <a href="index.jsp" class="back-link">Back to Home</a>
</div>

</body>
</html>