function loadDetails() {

    loadProducts();
    loadStatus();

}

async function loadProducts() {

    const response = await fetch("LoadManageProducts");

    if (response.ok) {

        //console.log("ok");

        const json = await response.json();

        if (json.status) {
            //if status is true

            if (json.status == null) {

                //if json status is null

                Swal.fire({
                    icon: "info",
                    title: "Cant Find Products",
                    text: "We can't find products right now, please try again later or please contact support for more details"
                });

            } else {
                //if status isn't null

                if (json.message == "1") {

                    Swal.fire({
                        icon: "warning",
                        title: "Cant Load Products",
                        text: "Please add products to manage status"
                    }).then(() =>{
                        
                        window.location = "addproduct.html";
                        
                    });

                } else {
                    //if product have

                    //console.log(json);

                    let productMainCardContainer = document.getElementById("productMainCardContainer");
                    let productSecondContainers = document.getElementById("productSecondContainer");
                    productMainCardContainer.innerHTML = "";

                    json.productsList.forEach(products => {

                        let cloneContainer = productSecondContainers.cloneNode(true);
                        cloneContainer.querySelector("#product-img-1").src = "product-images//" + products.id + "//image2.jpg";
                        cloneContainer.querySelector("#product-caegory").innerHTML = products.category.cat_name;
                        cloneContainer.querySelector("#product-brand").innerHTML = products.model.model_name;
                        cloneContainer.querySelector("#product-model").innerHTML = products.model.brand.brand_name;

                        //for brand
                        if (products.quality.quality_name == "Used") {

                            cloneContainer.querySelector("#product-quality").classList = "condition-badge used";
                            cloneContainer.querySelector("#product-quality").innerHTML = products.quality.quality_name;

                        } else {

                            cloneContainer.querySelector("#product-quality").classList = "condition-badge brand-new";
                            cloneContainer.querySelector("#product-quality").innerHTML = products.quality.quality_name;

                        }

                        cloneContainer.querySelector("#product-title").innerHTML = products.title;

                        //for status
                        if (products.status.status_name == "Not Availbale") {

                            cloneContainer.querySelector("#product-status").classList = "badge-status badge-deactive";
                            cloneContainer.querySelector("#product-status").innerHTML = products.status.status_name;

                        } else {

                            cloneContainer.querySelector("#product-status").classList = "badge-status badge-active";
                            cloneContainer.querySelector("#product-status").innerHTML = products.status.status_name;

                        }

                        cloneContainer.querySelector("#product-price").innerHTML = new Intl.NumberFormat(
                                "en-US", {minimumFractionDigits: 2}).format(products.price);

                        cloneContainer.querySelector("#product-quantity").innerHTML = products.qty;

                        //for date time
                        let dateTime = new Date(products.datetime_added);

                        cloneContainer.querySelector("#product-added-date").innerHTML = dateTime.toDateString();

                        //set checkbox

                        const checkbox = cloneContainer.querySelector("#productCheck");
                        checkbox.dataset.productId = products.id; //set the product id in the checkbox

                        productMainCardContainer.appendChild(cloneContainer);

                    });
                    
                }

            }

        } else {

            Swal.fire({
                icon: "warning",
                title: "Manage Products",
                text: json.message
            });

        }

    } else {

        if (response.status === 401) {

            Swal.fire({
                icon: "warning",
                title: "Login Message",
                text: "Please login to account before manage products, because your account can't find"
            }).then(() => {

                window.location = "adminsignin.html";

            });

        } else {

            Swal.fire({
                icon: "warning",
                title: "Manage Products",
                text: json.message
            });

        }

    }

}

//locd status

async function loadStatus() {

    const response = await fetch("loadProductStatus");

    if (response.ok) {

        //console.log("ok");

        const json = await response.json();

        if (json.status) {
            //if status is ok

            if (json.status == null) {

                Swal.fire({
                    icon: "warning",
                    title: "Cant Load Change Status",
                    text: "We can't load change status in this moment, Please try again later or contact support for fix the issue"
                });

            } else {
                //console.log(json);

                let statusSelect = document.getElementById("changeStatus");

                json.statusList.forEach(status => {

                    let option = document.createElement("option");

                    option.value = status.status_id;
                    option.innerHTML = status.status_name;

                    statusSelect.appendChild(option);

                });

            }

        } else {

            Swal.fire({
                icon: "warning",
                title: "Status Error",
                text: json.message
            });

        }

    } else {

        Swal.fire({
            icon: "warning",
            title: "Status Error",
            text: json.message
        });

    }

}

//change status
async function changeStatus() {

    const Status = document.getElementById("changeStatus").value;

    //for checkbox
    const allCheckBox = document.querySelectorAll("#productCheck");

    const selectProductsId = [];

    allCheckBox.forEach(checkBox => {

        if (checkBox.checked) {

            const productId = checkBox.dataset.productId;
            selectProductsId.push(productId);

        }

    });

    //for checkbox

    //console.log(selectProductsId);
    //console.log(Status);

    const statusData = {

        productId: selectProductsId,
        status: Status

    };

    const jsonStatus = JSON.stringify(statusData);

    const response = await fetch(
            "LoadManageProducts",
            {
                method: "POST",
                headers: {
                    "Content-Type": "application/json"
                },

                body: jsonStatus
            }

    );

    if (response.ok) {

        //console.log("ok");

        const json = await response.json();

        if (json.status) {
            //if sttaus is true

            if (json.status == null) { //if status null

                Swal.fire({
                    icon: "info",
                    title: "Cant Find Products",
                    text: "We can't find products in this moment, please try again later or please contact support for fix the issue"
                });

            } else {

                //is status isn't null

                //console.log(json);

                if (json.message == "1") {

                    Swal.fire({
                        icon: "success",
                        title: "Status Change Success",
                        text: "Product Status Update Succesfully"
                    }).then(() => {

                        window.location.reload();

                    });

                } else {

                    Swal.fire({
                        icon: "warning",
                        title: "Status Change Cancle",
                        text: json.message
                    });

                }

            }

        } else {

            Swal.fire({
                icon: "warning",
                title: "Status Change Cancle",
                text: json.message
            });

        }

    } else {

        if (response.status === 401) {

            Swal.fire({
                icon: "warning",
                title: "Login Message",
                text: "Please login to account before manage products, because your account can't find"
            }).then(() => {

                window.location = "adminsignin.html";

            });

        } else {

            Swal.fire({
                icon: "warning",
                title: "Status Change Cancle",
                text: json.message
            });

        }

    }

}
