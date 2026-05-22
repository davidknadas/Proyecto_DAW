document.getElementById('athleteForm').addEventListener('submit', function(e) {
    e.preventDefault(); 
    const name = document.getElementById('name').value;
    const level = document.getElementById('level').value;
    const resultDiv = document.getElementById('result');
    resultDiv.innerHTML = `El atleta <strong>${name}</strong> ha sido registrado en la categoría <strong>${level}</strong>.`;
    this.reset();
});
