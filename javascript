fetch("http://localhost:8080/api/calculate", {
  method: "POST",
  headers: {
    "Content-Type": "application/json"
  },
  body: JSON.stringify({
    expression: "10 + 5 * 2"
  })
})
.then(res => res.json())
.then(data => console.log(data));
