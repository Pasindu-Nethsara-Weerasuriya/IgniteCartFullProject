async function loadMainDetails() {

    const response = await fetch("LoadMDetailsMP");


    if (response.ok) {

        const json = await response.json();

        if (json.status) {

            loadOptions("category", json.categoryList, "cat_id", "cat_name");
            loadOptions("brand", json.brandList, "brand_id", "brand_name");
            loadOptions("quality", json.qualityList, "quality_id", "quality_name");
            loadOptions("color", json.colorList, "color_id", "color_name");

            updateProductView(json);

        } else {

            Swal.fire({
                icon: "error",
                title: "Oops...",
                text: "Something went wrong!"
            });

        }


    } else {

        Swal.fire({
            icon: "error",
            title: "Oops...",
            text: "Something went wrong!"
        });

    }

}

function loadOptions(prefix, dataList, dataID, property) {

    let selectData = document.getElementById(prefix);

    dataList.forEach(item => {

        const option = document.createElement("option");
        option.innerHTML = item[property];
        option.value = item[dataID];
        selectData.appendChild(option);
    });

}

// sort the products
async function sortProduct(firstResult) {

    const categoryId = document.getElementById("category").value;
    const brandId = document.getElementById("brand").value;
    const qualityId = document.getElementById("quality").value;
    const colorId = document.getElementById("color").value;

    //console.log(categoryId);
    //console.log(brandId);
    //console.log(qualityId);
    //console.log(categoryId);
    const sliderInstance = $("#priceRange").data("ionRangeSlider");

    const price_range_start = sliderInstance.result.from;
    const price_range_end = sliderInstance.result.to;

    const searh = {

        categoryId: categoryId,
        brandId: brandId,
        qualityId: qualityId,
        colorId: colorId,
        priceStart: price_range_start,
        priceEnd: price_range_end,
        firstResult: firstResult

    };

    const SearchJson = JSON.stringify(searh);

    const response = await fetch(
            "SortProduct",
            {
                method: "POST",
                headers: {
                    "Content-Type": "application/json"
                },
                body: SearchJson
            }

    );

    if (response.ok) {

        //console.log("ok");

        const json = await response.json();

        if (json.status) {

            updateProductView(json);

            Swal.fire({
                icon: "success",
                title: "Welcome to Ignitecart",
                text: "Product Loading Success"
            });

            //console.log(json);

        } else {

            Swal.fire({
                icon: "error",
                title: "Welcome to Ignitecart",
                text: "Something Went Wrong"
            });

        }

    } else {

        Swal.fire({
            icon: "error",
            title: "Welcome to Ignitecart",
            text: "Something Went Wrong, Contact Admin"
        });

    }

}

//for show products
const product_container = document.getElementById("product-container"); //perent tag of product card in products
const pagination_button = document.getElementById("pagination-button");
let currentPageCount = 0;

function updateProductView(json) {

    const product_list = document.getElementById("product-list");

    //console.log(json);

    product_list.innerHTML = "";

    json.productList.forEach(products => {

        let productListclone = product_container.cloneNode(true);
        productListclone.querySelector("#product-a1").href = "singleproductview.html?id=" + products.id;
        productListclone.querySelector("#product-Img").src = "product-images//" + products.id + "//image3.jpg";
        productListclone.querySelector("#product-title").innerHTML = products.title;
        productListclone.querySelector("#product-qty").innerHTML = `${products.qty}&nbsp;Items Available`;
        productListclone.querySelector("#product-price").innerHTML = new Intl.NumberFormat
                ("en-US", {minimumFractionDigits: 2}).format(products.price);

        productListclone.querySelector("#product-addtoCart").addEventListener("click", (e) => {

            addToCart(products.id, 1);
            e.preventDefault();

        });

        product_list.appendChild(productListclone);

    });

    let pagination_container = document.getElementById("pagination-container");
    pagination_container.innerHTML = "";
    let allProductCount = json.allProductCount;//get the all product count from loadMDDeatils
    let productPerPage = 6;
    let pages = Math.ceil(allProductCount / productPerPage);
    //console.log(pages);

    if (currentPageCount !== 0) {

        let paginationButtonPrevClone = pagination_button.cloneNode(true);
        paginationButtonPrevClone.innerHTML = "<";
        paginationButtonPrevClone.addEventListener("click", (e) => {

            currentPageCount--;
            sortProduct(currentPageCount * productPerPage);

        });

        pagination_container.appendChild(paginationButtonPrevClone);

    }

    for (let i = 0; i < pages; i++) {

        let paginationButtonClone = pagination_button.cloneNode(true);
        paginationButtonClone.innerHTML = i + 1;

        paginationButtonClone.addEventListener("click", (e) => {

            currentPageCount = i;
            sortProduct(i * productPerPage);
            e.preventDefault();

        });

        if (i === Number(currentPageCount)) {

            paginationButtonClone.className = "btn btn-primary";

        } else {

            paginationButtonClone.className = "btn btn-success";

        }

        pagination_container.appendChild(paginationButtonClone);

    }

    if (currentPageCount !== (pages - 1)) {

        let paginationButtonNextClone = pagination_button.cloneNode(true);
        paginationButtonNextClone.innerHTML = ">";

        paginationButtonNextClone.addEventListener("click", (e) => {

            currentPageCount++;
            sortProduct(currentPageCount * productPerPage);
            e.preventDefault();
        });

        pagination_container.appendChild(paginationButtonNextClone);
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
