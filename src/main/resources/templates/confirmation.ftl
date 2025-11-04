<#-- confirmation.ftl -->
<!DOCTYPE html>
<html>
<head>
    <title>Potwierdzenie przelewu</title>
    <style>
        @page {
            size: A4;
            margin: 2cm 2cm 2cm 2cm;
            @top-center {
                content: element(header);
            }
            @bottom-center {
                content: element(footer);
            }
        }

        body {
            font-family: sans-serif;
        }

        .header {
            position: running(header);
            display: flex;
            justify-content: space-between;
            align-items: flex-start;
            margin-bottom: 20px;
            border-bottom: 1px solid #000;
            padding-bottom: 10px;
        }

        .logo {
            font-weight: bold;
            font-size: 18px;
        }

        img {
            display: none;
        }

        .date {
            text-align: right;
        }

        .content {
            margin-bottom: 20px;
        }

        .transaction {
            margin-bottom: 30px;
            page-break-inside: avoid;
        }

        .footer {
            position: running(footer);
            text-align: center;
            font-size: 12px;
            border-top: 1px solid #000;
            padding-top: 10px;
        }

        .page-number::after {
            content: counter(page) " z " counter(pages);
        }
    </style>
</head>
<body>

<div class="header">
    <div class="logo">BANK LOGO</div>
    <div class="date">
        <p>Data: ${confirmationDate}</p>
    </div>
</div>

<div class="content">
    <h1>Potwierdzenie przelewów</h1>
    <p>
        Zlecenia przelewów zostały przyjęte do realizacji.
    </p>

    <#list transactions as transaction>
    <div class="transaction">
        <h2>Transakcja ${transaction?index + 1}</h2>
        <p>
            <strong>Szczegóły transakcji:</strong>
        </p>
        <p>
            Rachunek nadawcy: ${transaction.senderAccount}<br/>
            Rachunek odbiorcy: ${transaction.receiverAccount}<br/>
            Kwota: ${transaction.amount} ${transaction.currency}<br/>
            Tytuł: ${transaction.title}<br/>
            Data zlecenia: ${transaction.orderDate}<br/>
            Data realizacji: ${transaction.executionDate}
        </p>
        <h3>Komunikat płatniczy ISO 20022:</h3>
        <div class="iso-message" style="font-family: monospace; white-space: pre;">
            [ISO 20022 Message - XML content would be displayed here]
        </div>
    </div>
    </#list>
</div>

<div class="footer">
    <p>Dokument wygenerowany przez system bankowy</p>
    <p class="page-number">Strona </p>
</div>

</body>
</html>
