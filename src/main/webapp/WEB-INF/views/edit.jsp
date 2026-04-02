<html>
<body>

<form action="/updateExpense" method="post">
<input type="hidden" name="id" value="${expense.id}">
<input name="name" value="${expense.name}">
<input name="amount" value="${expense.amount}">
<button>Update</button>
</form>

</body>
</html>