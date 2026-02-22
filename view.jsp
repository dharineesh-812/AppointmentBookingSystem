<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Booked Appointments</title>
    <style>
        body { font-family: 'Segoe UI', Arial, sans-serif; background-color: #7267cb; display: flex; justify-content: center; align-items: center; height: 100vh; margin: 0; }
        .container { background: white; padding: 40px; border-radius: 20px; box-shadow: 0 10px 30px rgba(0,0,0,0.2); width: 800px; text-align: center; }
        h2 { color: #333; margin-bottom: 30px; font-size: 28px; }
        table { width: 100%; border-collapse: collapse; margin-bottom: 20px; border-radius: 10px; overflow: hidden; }
        th { background-color: #7267cb; color: white; padding: 15px; text-align: center; font-weight: 600; }
        td { padding: 15px; border-bottom: 1px solid #eee; color: #555; text-align: center; }
        tr:last-child td { border-bottom: none; }
        tr:hover { background-color: #f9f9fb; }
        .back-link { color: #666; text-decoration: none; font-size: 16px; transition: 0.3s; }
        .back-link:hover { color: #7267cb; }
    </style>
</head>
<body>

<div class="container">
    <h2>Booked Appointments</h2>

    <table>
        <thead>
            <tr>
                <th>ID</th>
                <th>Client Name</th>
                <th>Service</th>
                <th>Date</th>
                <th>Time</th>
            </tr>
        </thead>
        <tbody>
            <tr>
                <td>101</td>
                <td><strong>Badhma</strong></td>
                <td>General Checkup</td>
                <td>2026-03-10</td>
                <td>10:30 AM</td>
            </tr>
            <tr>
                <td>102</td>
                <td><strong>Darshan</strong></td>
                <td>Dental Cleaning</td>
                <td>2026-03-12</td>
                <td>02:15 PM</td>
            </tr>
            <tr>
                <td>103</td>
                <td><strong>Akash</strong></td>
                <td>Consultation</td>
                <td>2026-03-15</td>
                <td>09:00 AM</td>
            </tr>
        </tbody>
    </table>

    <br>
    <a href="index.jsp" class="back-link">Back to Home</a>
</div>

</body>
</html>