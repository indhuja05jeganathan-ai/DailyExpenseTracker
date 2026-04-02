<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>

<div class="container mt-4">

<h2>Expense Tracker</h2>

<form action="addExpense" method="post" class="row g-2">
<input name="name" placeholder="Name" class="form-control col">
<input name="amount" placeholder="Amount" class="form-control col">
<button class="btn btn-primary col">Add</button>
</form>

<div class="row mt-4">
<c:forEach var="e" items="${expenses}">
<div class="col-md-4">
<a href="view/${e.id}">
<div class="card p-3">
<h5>${e.name}</h5>
<p>₹ ${e.amount}</p>
</div>
</a>
</div>
</c:forEach>
</div>

</div>

</body>
</html>