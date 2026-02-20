// Payment completed. It can be a successful failure.
payhere.onCompleted = function onCompleted(orderId) {
    console.log("Payment completed. OrderID:" + orderId);
    // Note: validate the payment and show success or failure page to the customer
};

// Payment window closed
payhere.onDismissed = function onDismissed() {
    // Note: Prompt user to pay again or show an error page
    console.log("Payment dismissed");
};

// Error occurred
payhere.onError = function onError(error) {
    // Note: show an error page
    console.log("Error:" + error);
};

//create onload function for get the product id from url
async  function LoadProductDetails() {

    // get the details from url
    const searchParams = new URLSearchParams(window.location.search);

    if (searchParams.has("id")) {

        //get id from url if id has true
        const ProductId = searchParams.get("id");
        //console.log(ProductId);

        const response = await fetch("LoadSingleProduct?id=" + ProductId);

        if (response.ok) {

            //console.log(response);

            const json = await  response.json();

            if (json.status) {

                //if status is true

                //console.log(json);

                //single product images

                //main image
                document.getElementById("mainImage").src = "product-images\\" + json.product.id + "\\image1.jpg";
                // main image

                //secondary images

                document.getElementById("secimage1").src = "product-images\\" + json.product.id + "\\image1.jpg";
                document.getElementById("secimage2").src = "product-images\\" + json.product.id + "\\image2.jpg";
                document.getElementById("secimage3").src = "product-images\\" + json.product.id + "\\image3.jpg";

                //secondary images

                //single product images

                //set header title
                document.getElementById("ptitle").innerHTML = json.product.title;
                //set header title
                document.getElementById("productname").innerHTML = `<strong >Product Name:</strong>&nbsp;${json.product.title}`;

                //product pice without discount
                const beforeDiscount = document.getElementById("productPrice").innerHTML = new Intl.NumberFormat("en-US", {
                    minimumFractionDigits: 2}).format(json.product.price);

                const discounPrecentage = document.getElementById("discoutPrecentage").innerHTML = `<span>&nbsp;-${json.product.discount_precentage}%</span>`;

                //calculate the price after dicount

                const price = json.product.price;
                const discount = json.product.discount_precentage;

                const final_price = price - (price * (discount) / 100);

                //console.log("finalprice " + final_price);

                //calculate the price after dicount               

                //calculate the sving price

                const saving_price = price - final_price;

                //console.log("saving " + saving_price);

                //calculate the sving price

                document.getElementById("savingprice").innerHTML = `Save LKR` + " " + `${saving_price}`;

                //format the final price
                document.getElementById("afterdiscountPrice").innerHTML = `LKR` + " " + new Intl.NumberFormat("en-US",
                        {minimumFractionDigits: 2}).format(`${final_price}`);

                document.getElementById("productqty").innerHTML = `${json.product.qty}` + " " + `Items in stock`;
                document.getElementById("prdescription").innerHTML = json.product.description;
                document.getElementById("warranty").innerHTML = `${json.product.warranty}` + " " + `Month`;
                document.getElementById("returnPolicy").innerHTML = `${json.product.return_policy}` + " " + `Month`;

                //add to cart section
                const addTocartmain = document.getElementById("addTocartBmain");
                addTocartmain.addEventListener(
                        "click", (e) => {
                    addToCart(json.product.id, document.getElementById("qty_input").value);
                });
                //add to cart section

                //for checkout button disable
                if (parseInt(json.product.qty) === 0) {

                    const checkout = document.getElementById("checkOut");
                    checkout.disabled = true;


                } else {

                    const checkout = document.getElementById("checkOut");
                    checkout.disabled = false;
                }

                //for qty input disable
                if (parseInt(json.product.qty) === 0) {

                    const qtyInput = document.getElementById("qty_input");
                    qtyInput.disabled = true;


                } else {

                    const qtyInput = document.getElementById("qty_input");
                    qtyInput.disabled = false;

                }


                //for checkout
                const checkout = document.getElementById("checkOut");

                const swalWithBootstrapButtons = Swal.mixin({
                    customClass: {
                        confirmButton: "btn btn-success",
                        cancelButton: "btn btn-danger me-2"
                    },
                    buttonsStyling: false
                });

                checkout.addEventListener("click", (e) => {

                    swalWithBootstrapButtons.fire({
                        title: "Are you sure?",
                        text: "You won't be able to revert this!",
                        icon: "warning",
                        showCancelButton: true,
                        confirmButtonText: "Yes",
                        cancelButtonText: "No",
                        reverseButtons: true
                        
                    }).then((result) => {
                        if (result.isConfirmed) {
                            swalWithBootstrapButtons.fire({
                                title: "Success!",
                                text: "Checkout Confirmed.",
                                icon: "success"
                            });
                            //send the product qty and id for checkout process
                            checkOut(json.product.id, document.getElementById("qty_input").value, final_price);

                        } else if (
                                /* Read more about handling dismissals below */
                                result.dismiss === Swal.DismissReason.cancel
                                ) {
                            swalWithBootstrapButtons.fire({
                                title: "Cancelled",
                                text: "Checlout Cancelled",
                                icon: "error"
                            });
                        }
                    });

                });                

                //similar product section

                let similar_productmain = document.getElementById("similarProductMain");
                let  productHtml = document.getElementById("similarProduct");
                similar_productmain.innerHTML = "";

                json.productList.forEach(plist => {

                    let productCloneHtml = productHtml.cloneNode(true);
                    productCloneHtml.querySelector("#similarProduct-a").href = "singleproductview.html?id=" + plist.id;
                    productCloneHtml.querySelector("#similarProductImage").src = "product-images\\" + plist.id + "\\image1.jpg";
                    productCloneHtml.querySelector("#similarProductTitle").innerHTML = plist.title;
                    productCloneHtml.querySelector("#similarProductPrice").innerHTML = `<strong>Price:&nbsp;</strong>`
                            + new Intl.NumberFormat("en-US", {minimumFractionDigits: 2}).format(`${plist.price}`);

                    similar_productmain.appendChild(productCloneHtml);

                });

                //similar product section

            } else {

                window.location = "index.html";

            }

        } else {

            window.location = "index.html";

        }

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

//checkout section

async function checkOut(productId, qty, productPrice) {
    let ProductPrice = productPrice;
    let productTotal = ProductPrice * qty;

    const data = {

        productId: productId,
        productQty: qty,
        totalPrice: productTotal

    };

    const CheckoutJson = JSON.stringify(data);

    const response = await fetch(
            "Checkout",
            {
                method: "POST",
                headers: {

                    "Content-Type": "application/json"

                },
                body: CheckoutJson
            }

    );

    if (response.ok) {

        //console.log("Ok");

        const json = await response.json();

        if (json.status) {

            //if status is true this will print in console
            //console.log(json);

            payhere.startPayment(json.PayhereObject); //call the parameter in checkout.jsva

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
                text: "Please Signin to Purchase Product",
            }).then(() => {

                window.location = "signin.html";

            });

        }

    }

}
