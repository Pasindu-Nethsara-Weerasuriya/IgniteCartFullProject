function loadData() {

    //console.log("ok");
    loadStatus();
    loadOrders();

}

async function loadStatus() {

    //console.log("status");

    const response = await fetch("OrderStatus");

    if (response.ok) {

        const json = await response.json();

        if (json.status) {

            //console.log(json);

            if (json.orderStatusList == null) {

                Swal.fire({
                    icon: "warning",
                    title: "Oops...",
                    text: "Please check order status list"
                });

            } else {

                let select = document.getElementById("bulkStatusSelect");

                json.orderStatusList.forEach(status => {

                    let option = document.createElement("option");
                    option.value = status.or_status_id;
                    option.innerHTML = status.status;

                    select.appendChild(option);

                });

            }

        }

    } else {

        if (response.status == 401) {

            Swal.fire({
                icon: "warning",
                title: "Oops...",
                text: "Please login to view Orders"
            }).then(() => {

                window.location = "adminsignin.html";

            });

        }

    }

}

async function loadOrders() {

    //console.log("ok");

    const response = await fetch("loadOrderDetails");

    if (response.ok) {

        const json = await response.json();

        if (json.status) {

            // if status is true

            //console.log(json);

            let maincontainer = document.getElementById("ordersGrid");
            let secondContainer = document.getElementById("secondContainer");
            maincontainer.innerHTML = "";

            json.orderList.forEach(orderList => {

                let cloneContainer = secondContainer.cloneNode(true);

                const checkbox = cloneContainer.querySelector(".order-checkbox");
                checkbox.dataset.ordeId = orderList.orders.order_id;

                cloneContainer.querySelector("#order-o-id").innerHTML = `Order Id:-&nbsp;${orderList.orders.order_id}`;
                cloneContainer.querySelector("#order-img-1").src = "product-images//" + orderList.product.id + "//image3.jpg";
                cloneContainer.setAttribute("order-o-id", orderList.orders.order_id);
                cloneContainer.querySelector("#order-p-name").innerHTML = orderList.product.title;
                cloneContainer.querySelector("#order-p-q").innerHTML = orderList.or_item_qty;
                cloneContainer.querySelector("#order-u-email").innerHTML = orderList.orders.users.email;
                cloneContainer.querySelector("#order-person-details").innerHTML = orderList.orders.users.fname + " " + orderList.orders.users.lname + " | " + orderList.orders.users.mobile;
                cloneContainer.querySelector("#order-p-ad-1").innerHTML = orderList.orders.address.line1 + ",";
                cloneContainer.querySelector("#order-p-ad-2").innerHTML = orderList.orders.address.line2 + ",";
                cloneContainer.querySelector("#order-p-ad-3").innerHTML = orderList.orders.address.postal_code + ",";
                cloneContainer.querySelector("#order-p-ad-4").innerHTML = orderList.orders.address.city.city_name;
                cloneContainer.querySelector("#order-date").innerHTML = orderList.orders.date;
                cloneContainer.querySelector("#order-price").innerHTML = new Intl.NumberFormat(
                        "en-US", {minimumFractionDigits: 2}).format(orderList.orders.total);
                cloneContainer.querySelector("#order-status").innerHTML = orderList.orders.orderStatus.status;
                maincontainer.appendChild(cloneContainer);

            });

        }

    } else {

        if (response.status == 401) {

            Swal.fire({
                icon: "warning",
                title: "Oops...",
                text: "Please login to view Orders"
            }).then(() => {

                window.location = "adminsignin.html";

            });

        }

    }

}

async function orderStatusChange() {

    const allcheckBox = document.querySelectorAll(".order-checkbox");

    //for order id in checkbox start
    const selectOrderIds = [];

    allcheckBox.forEach((checkBox) => {

        if (checkBox.checked) {

            const OrderId = checkBox.dataset.ordeId;
            selectOrderIds.push(OrderId);

        }

    });
    //for order id in checkbox end

    const orderStatus = document.getElementById("bulkStatusSelect").value;

    //console.log(selectOrderIds);

    //console.log(orderStatus);

    const orderdata = {

        orderId: selectOrderIds,
        orderStatus: orderStatus

    };

    const orderJson = JSON.stringify(orderdata)

    const response = await fetch(
            "ChangeOrderStatus",
            {
                method: "POST",
                headers: {
                    "Content-Type": "application/json"
                },
                body: orderJson
            }

    );

    if (response.ok) {

        //console.log("ok");

        const json = await response.json();

        if (json.status) {

            //if status true                        
            //console.log(json);

            if (json.message == "1") {

                Swal.fire({
                    icon: "success",
                    title: "Order Manage",
                    text: "order Status Updated"
                }).then(() =>{
                    
                    window.location.reload();
                    
                });

            }

        } else {

            Swal.fire({
                icon: "warning",
                title: "Oops...",
                text: json.message
            });

        }

    }

}
