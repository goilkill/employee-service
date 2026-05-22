<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Employee Profile — ${employee.firstName} ${employee.lastName}</title>
    <style>
        * { box-sizing: border-box; margin: 0; padding: 0; }
        body {
            font-family: 'Segoe UI', Arial, sans-serif;
            background: #f0f2f5;
            display: flex;
            justify-content: center;
            align-items: center;
            min-height: 100vh;
            padding: 20px;
        }
        .card {
            background: white;
            border-radius: 12px;
            box-shadow: 0 4px 20px rgba(0,0,0,0.1);
            max-width: 500px;
            width: 100%;
            overflow: hidden;
        }
        .card-header {
            background: linear-gradient(135deg, #2c3e50, #3498db);
            color: white;
            padding: 30px;
            text-align: center;
        }
        .avatar {
            width: 80px;
            height: 80px;
            border-radius: 50%;
            background: rgba(255,255,255,0.3);
            display: flex;
            align-items: center;
            justify-content: center;
            font-size: 32px;
            margin: 0 auto 15px;
        }
        .card-header h1 { font-size: 22px; font-weight: 600; }
        .card-header .employee-id { font-size: 13px; opacity: 0.8; margin-top: 5px; }
        .card-body { padding: 25px; }
        .field {
            display: flex;
            align-items: center;
            padding: 12px 0;
            border-bottom: 1px solid #f0f0f0;
        }
        .field:last-child { border-bottom: none; }
        .field-icon { width: 36px; font-size: 18px; color: #3498db; }
        .field-content { flex: 1; }
        .field-label { font-size: 11px; color: #999; text-transform: uppercase; letter-spacing: 0.5px; }
        .field-value { font-size: 15px; color: #333; margin-top: 2px; }
        .no-data { color: #bbb; font-style: italic; }
    </style>
</head>
<body>
<div class="card">
    <div class="card-header">
        <div class="avatar">&#128100;</div>
        <h1>${employee.firstName} ${employee.lastName}</h1>
        <div class="employee-id">ID: ${employee.id}</div>
    </div>
    <div class="card-body">
        <div class="field">
            <div class="field-icon">&#9993;</div>
            <div class="field-content">
                <div class="field-label">Email</div>
                <div class="field-value">
                    <#if employee.email??>${employee.email}<#else><span class="no-data">Not provided</span></#if>
                </div>
            </div>
        </div>
        <div class="field">
            <div class="field-icon">&#128222;</div>
            <div class="field-content">
                <div class="field-label">Phone</div>
                <div class="field-value">
                    <#if employee.phone??>${employee.phone}<#else><span class="no-data">Not provided</span></#if>
                </div>
            </div>
        </div>
        <div class="field">
            <div class="field-icon">&#127961;</div>
            <div class="field-content">
                <div class="field-label">City</div>
                <div class="field-value">
                    <#if employee.city??>${employee.city}<#else><span class="no-data">Not provided</span></#if>
                </div>
            </div>
        </div>
        <div class="field">
            <div class="field-icon">&#127757;</div>
            <div class="field-content">
                <div class="field-label">Country</div>
                <div class="field-value">
                    <#if employee.country??>${employee.country}<#else><span class="no-data">Not provided</span></#if>
                </div>
            </div>
        </div>
    </div>
</div>
</body>
</html>
