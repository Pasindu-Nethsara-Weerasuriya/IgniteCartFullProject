async function loadAllProducts() {

    //console.log("ok");

    const response = await fetch("loadAllProducts");

    if (response.ok) {

        const json = await response.json();

        if (json.status) {

            //console.log(json);

            if (json.status == null) {

                Swal.fire({
                    icon: "info",
                    title: "IgniteCartLk",
                    text: "No Products to show"
                });

            } else {

                let mainContainer = document.getElementById("mainContainer");
                let secondContainer = document.getElementById("secondContainer");
                mainContainer.innerHTML = "";

                json.productsList.forEach(products => {

                    let cloneContainer = secondContainer.cloneNode(true);
                    cloneContainer.querySelector("#product-img-1").src = "product-images//" + products.id + "//image3.jpg";
                    cloneContainer.querySelector("#product-cart").addEventListener("click", (e) => {

                        addToCart(products.id, 1);

                    });

                    cloneContainer.querySelector("#product-title").innerHTML = products.title;
                    cloneContainer.querySelector("#product-price").innerHTML = new Intl.NumberFormat(
                            "en-US", {minimumFractionDigits: 2}).format(products.price);

                    if (products.quality.quality_name == "Brand New") {

                        cloneContainer.querySelector("#product-quality").classList = "badge rounded border border-success fs-6 fw-bold bg-light text-success";
                        cloneContainer.querySelector("#product-quality").innerHTML = products.quality.quality_name;

                    } else {

                        cloneContainer.querySelector("#product-quality").classList = "badge rounded border border-danger fs-6 fw-bold bg-light text-danger";
                        cloneContainer.querySelector("#product-quality").innerHTML = products.quality.quality_name;

                    }

                    if (products.status.status_name == "Available" & parseInt(products.qty) !== 0) {


                        cloneContainer.querySelector("#product-availability").classList = "fs-6 fw-bold text-success";
                        cloneContainer.querySelector("#product-availability").innerHTML = products.status.status_name;

                    } else if (parseInt(products.qty) === 0) {

                        cloneContainer.querySelector("#product-availability").classList = "fs-6 fw-bold text-danger";
                        cloneContainer.querySelector("#product-availability").textContent = "Out Of Stock";
                        cloneContainer.querySelector("#product-qty").innerHTML = products.qty;
                        cloneContainer.querySelector("#product-qty2").classList = "fs-6 fw-bold text-danger";

                    } else {

                        cloneContainer.querySelector("#product-availability").classList = "fs-6 fw-bold text-danger";
                        cloneContainer.querySelector("#product-availability").innerHTML = products.status.status_name;

                    }

                    cloneContainer.querySelector("#product-a-1").href = "singleproductview.html?id=" + products.id;

                    mainContainer.appendChild(cloneContainer);

                });

            }

        } else {

            Swal.fire({
                icon: "warning",
                title: "IgniteCartLk",
                text: json.message
            });

        }

    } else {

        Swal.fire({
            icon: "warning",
            title: "IgniteCartLk",
            text: json.message
        });

    }

}

async function addToCart(productId, qty) {

    //console.log(productId, qty);

    const response = await fetch("AddToCart?prId=" + productId + "&qty=" + qty);

    if (response.ok) {

        const json = await response.json(); //await response.text()

        if (json.status) {

            if (json.message == "2") {

                Swal.fire({
                    icon: "success",
                    title: "Product Cart",
                    text: "New Product add to cart Successfully"
                });

            } else if (json.message == "1") {

                Swal.fire({
                    icon: "warning",
                    title: "Product Cart",
                    text: "Please login before add product to cart"
                }).then(() => {

                    window.location = "signin.html";

                });

            } else if (json.message == "3") {

                Swal.fire({
                    icon: "success",
                    title: "Product Cart",
                    text: "Product Quantity Updated Successfully"
                });

            } else if (json.message == "4") {

                Swal.fire({
                    icon: "warning",
                    title: "Product Cart",
                    text: "Insufficent Product Quantity, Please try again later"
                });

            } else if (json.message == "5") {

                Swal.fire({
                    icon: "warning",
                    title: "Product Cart",
                    text: "invalid Product"
                });

            } else if (json.message == "6") {

                Swal.fire({
                    icon: "warning",
                    title: "Product Cart",
                    text: "invalid Product"
                });

            } else if (json.message == "7") {

                Swal.fire({
                    icon: "warning",
                    title: "Product Cart",
                    text: "invalid Product Quantity"
                });

            }

        } else {

            Swal.fire({
                icon: "warning",
                title: "Product Cart",
                text: json.message
            });

        }

    } else {

        Swal.fire({
            icon: "warning",
            title: "Product Cart",
            text: json.message
        });

    }

}