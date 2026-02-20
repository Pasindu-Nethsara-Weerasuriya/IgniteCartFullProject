let myChart;

async function loadchartData() {
    const ctx = document.getElementById('myChart');

    try {
        const response = await fetch("SalesData");

        if (response.ok) {
            const json = await response.json();

            if (json.status) {

                if (myChart) {
                    myChart.destroy();
                }

                myChart = new Chart(ctx, {
                    type: 'bar',
                    data: {
                        labels: json.labels,
                        datasets: [{
                                label: 'Sales',
                                data: json.data,
                                backgroundColor: ['#0d6efd', '#198754', '#ffc107']
                            }]
                    },
                    options: {
                        responsive: true,
                        plugins: {
                            legend: {display: false}
                        }
                    }
                });

            } else {

                Swal.fire({
                    icon: "info",
                    title: "Oops...",
                    text: "Didn't Sell anything yet"
                });

            }
        }

    } catch (err) {

        console.error("Error loading chart data:", err);
    }

}

document.addEventListener("DOMContentLoaded", loadchartData);
