async function loadPurchaisedHistory() {

    //console.log("ok");

    const response = await fetch("PurchaisedProducts");

    if (response.ok) {

        //console.log("ok");

        const json = await response.json();

        if (json.status) {

            //console.log(json);

            if (json.orderList == null) {

                Swal.fire({
                    icon: "warning",
                    title: "Oops...",
                    text: "Please Purchase Products"
                }).then(() => {

                    window.location = "allproducts.html";

                });

            } else {

                let mainContainer = document.getElementById("mainContainer");
                let secondContainer = document.getElementById("secondContainer");

                mainContainer.innerHTML = "";

                json.orderList.forEach(orderItems => {

                    //console.log(orderItems);

                    secondContainerClone = secondContainer.cloneNode(true);
                    secondContainerClone.querySelector("#product-img1").src = "product-images//" + orderItems.product.id + "//image1.jpg";
                    secondContainerClone.querySelector("#product-title").innerHTML = orderItems.product.title;
                    secondContainerClone.querySelector("#product-price").innerHTML = new Intl.NumberFormat(
                            "en-US", {minimumFractionsDigits: 2}).format(orderItems.orders.total);
                    secondContainerClone.querySelector("#product-qty").innerHTML = orderItems.or_item_qty;

                    if (orderItems.orders.orderStatus.status == "Order Canceled" || orderItems.orders.orderStatus.status == "Return To Seller") {

                        secondContainerClone.querySelector("#product-order-status").innerHTML = orderItems.orders.orderStatus.status;
                        secondContainerClone.querySelector("#product-order-status").classList = "badge bg-danger text-dark";
                        secondContainerClone.querySelector("#product-order-confirm-btn").classList = "d-none";

                    } else if (orderItems.orders.orderStatus.status == "Order Received") {

                        secondContainerClone.querySelector("#product-order-status").innerHTML = orderItems.orders.orderStatus.status;
                        secondContainerClone.querySelector("#product-order-status").classList = "badge bg-success text-dark";
                        secondContainerClone.querySelector("#product-order-confirm-btn").classList = "d-none";

                    } else {

                        secondContainerClone.querySelector("#product-order-status").innerHTML = orderItems.orders.orderStatus.status;
                        secondContainerClone.querySelector("#product-order-status").classList = "badge bg-warning text-dark";
                        secondContainerClone.querySelector("#product-order-confirm-btn").classList = "btn btn-success btn-confirm d-block";

                    }


                    mainContainer.appendChild(secondContainerClone);

                });


            }


        } else {

            Swal.fire({
                icon: "warning",
                title: "Oops...",
                text: json.message
            });

        }

    } else {

        if (response.status === 401) {

            Swal.fire({
                icon: "warning",
                title: "Oops...",
                text: "Please login to account"
            }).then(() => {

                window.location = "signin.html";

            });

        }

    }

}