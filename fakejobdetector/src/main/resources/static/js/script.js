function analyzeJob() {

```
let text = document.getElementById("jobText").value;

fetch("/analyze", {
    method: "POST",
    headers: {
        "Content-Type": "application/json"
    },
    body: JSON.stringify({ description: text })
})
.then(res => res.json())
.then(data => {

    let result = document.getElementById("resultText");
    let score = document.getElementById("scoreText");
    let progress = document.getElementById("progress");
    let reasons = document.getElementById("reasons");

    result.innerText = data.result;
    score.innerText = data.score + "%";
    progress.style.width = data.score + "%";

    if(data.result === "FAKE JOB") {
        result.className = "fake";
        progress.style.background = "red";
    } else {
        result.className = "real";
        progress.style.background = "#00ffcc";
    }

    // Reasons
    reasons.innerHTML = "";

    data.reasons.forEach(r => {
        reasons.innerHTML += `<p>⚠️ ${r}</p>`;
    });

});
```

}
