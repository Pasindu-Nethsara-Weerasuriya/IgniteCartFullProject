async function LoadCartData() {

    const response = await fetch("LoadCartDetails");

    if (response.ok) {

        const json = await response.json();

        if (json.status) {
            //if status is true
            //console.log(json);

            let cart_main_container = document.getElementById("cart-main-container");
            let cart_s_container = document.getElementById("cart-s-container");
            cart_main_container.innerHTML = "";
            let total = 0;

            json.cartList.forEach(cart => {

                let cartClone = cart_s_container.cloneNode(true);
                cartClone.querySelector("#cart-img-1").src = "product-images//" + cart.product.id + "//image1.jpg";
                cartClone.querySelector("#singleProduct").href = "singleproductview.html?id="+cart.product.id;
                cartClone.querySelector("#cart-p-title").innerHTML = cart.product.title;
                cartClone.querySelector("#cart-p-qty").innerHTML = `Qty: ${cart.qty}`;
                let total = cart.qty * cart.product.price;
                cartClone.querySelector("#cart-p-fullpirce").innerHTML = Intl.NumberFormat("en-US",
                        {minimumFractionDigits: 2}).format(total);
                cartClone.querySelector("#cart-product-delete").addEventListener("click", (e) => {

                    cartProductRemove(cart.product.id);
                    e.preventDefault();

                });

                cart_main_container.appendChild(cartClone);
            });

        } else {

        }

    } else {

        if (response.status === 401) {

            Swal.fire({
                icon: "warning",
                title: "Product Cart",
                text: "Please Login befoe view cart"
            }).then(() => {

                window.location = "signin.html";

            });

        }
    }

}

async function cartProductRemove(productId) {

    const response = await fetch("DeleteFromCart?prId=" + productId);

    if (response.ok) {

        const json = await response.json();

        if (json.status) {

            //console.log(json);

            if (json.message == "1") {

                Swal.fire({
                    icon: "warning",
                    title: "Product Cart",
                    text: "Invalid Product"
                });

            } else if (json.message == "2") {

                Swal.fire({
                    icon: "warning",
                    title: "Product Cart",
                    text: "Please Login befoe remove product from cart"
                }).then(() => {

                    window.location = "signin.html";

                });

            } else if (json.message == "3") {

                Swal.fire({
                    icon: "warning",
                    title: "Product Cart",
                    text: "No Data Found"
                }).then(() => {

                    window.location = "signin.html";

                });

            } else if (json.message == "4") {

                Swal.fire({
                    icon: "success",
                    title: "Product Cart",
                    text: "product successfuly remove from cart"
                }).then(()=>{
                    
                    window.location.reload();                    
                    
                });

            } else if (json.message == "5") {

                Swal.fire({
                    icon: "warning",
                    title: "Product Cart",
                    text: "Can't find product"
                });

            } else {

                Swal.fire({
                    icon: "warning",
                    title: "Product Cart",
                    text: json.message
                });
            }

        }

    }
}
