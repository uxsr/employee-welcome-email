<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Welcome to ${companyName}!</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            line-height: 1.6;
            color: #333;
            max-width: 600px;
            margin: 0 auto;
            padding: 20px;
        }
        .header {
            background-color: #4CAF50;
            color: white;
            padding: 20px;
            text-align: center;
            border-radius: 8px 8px 0 0;
        }
        .content {
            background-color: #f9f9f9;
            padding: 30px;
            border-radius: 0 0 8px 8px;
        }
        .logo {
            width: 120px;
            height: 60px;
            background-color: #fff;
            margin: 0 auto 20px;
            display: flex;
            align-items: center;
            justify-content: center;
            border-radius: 8px;
            font-weight: bold;
            color: #4CAF50;
        }
        .employee-details {
            background-color: white;
            padding: 20px;
            border-radius: 8px;
            margin: 20px 0;
        }
        .detail-row {
            display: flex;
            justify-content: space-between;
            margin: 10px 0;
            padding: 8px 0;
            border-bottom: 1px solid #eee;
        }
        .signature {
            margin-top: 30px;
            padding-top: 20px;
            border-top: 2px solid #4CAF50;
        }
        .signature-box {
            background-color: #fff;
            padding: 15px;
            border-radius: 8px;
            text-align: center;
        }
        .footer {
            text-align: center;
            margin-top: 30px;
            color: #666;
            font-size: 12px;
        }
    </style>
</head>
<body>
    <div class="header">
        <div class="logo">
            TECHCORP
        </div>
        <h1>Welcome to Our Team!</h1>
    </div>
    
    <div class="content">
        <h2>Dear ${employee.firstName} ${employee.lastName},</h2>
        
        <p>We are thrilled to welcome you to <strong>${companyName}</strong>! We're excited to have you on board and look forward to the great work we'll accomplish together.</p>
        
        <div class="employee-details">
            <h3>Your Employee Details:</h3>
            <div class="detail-row">
                <strong>Name:</strong>
                <span>${employee.firstName} ${employee.lastName}</span>
            </div>
            <div class="detail-row">
                <strong>Email:</strong>
                <span>${employee.email}</span>
            </div>
            <div class="detail-row">
                <strong>Department:</strong>
                <span>${employee.department}</span>
            </div>
            <div class="detail-row">
                <strong>Position:</strong>
                <span>${employee.position}</span>
            </div>
            <div class="detail-row">
                <strong>Start Date:</strong>
                <span>${employee.hireDate?date?string["MMMM d, yyyy"]}</span>
            </div>
        </div>
        
        <p>Your journey with us begins now! We believe you'll bring valuable skills and fresh perspectives to our team.</p>
        
        <p>If you have any questions or need assistance, feel free to reach out to our HR department at <strong>${hrEmail}</strong>.</p>
        
        <p>Once again, welcome aboard!</p>
        
        <div class="signature">
            <div class="signature-box">
                <p><strong>Best regards,</strong></p>
                <div style="height: 40px; display: flex; align-items: center; justify-content: center; background-color: #f0f0f0; margin: 10px 0; border-radius: 4px;">
                    <em>Digital Signature</em>
                </div>
                <p><strong>${hrName}</strong><br>
                   ${hrPosition}<br>
                   ${companyName}</p>
            </div>
        </div>
    </div>
    
    <div class="footer">
        <p>&copy; ${.now?string('yyyy')} ${companyName}. All rights reserved.</p>
        <p>${companyAddress}</p>
        <p>This is an automated message. If you received this email by mistake, please ignore it.</p>
    </div>
</body>
</html>