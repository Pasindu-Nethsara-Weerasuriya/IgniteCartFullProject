async function manageUser() {

    //console.log("ok");

    const response = await fetch("LoaduserDataManage");

    if (response.ok) {

        const json = await response.json();

        if (json.status) {
            //if status is true

            //console.log(json);

            let mainContainer = document.getElementById("main-container");
            let secondContainer = document.getElementById("user-row-1");
            mainContainer.innerHTML = "";

            if (json.status == null) {

                Swal.fire({
                    icon: "warning",
                    title: "Oops...",
                    text: "No registers users"
                });

            } else {

                json.usersDataList.forEach((users, index) => {

                    let cloneContainer = secondContainer.cloneNode(true); //clone the users

                    cloneContainer.querySelector("#index").textContent = index + 1;
                    cloneContainer.querySelector("#userId").innerHTML = users.uid;
                    cloneContainer.querySelector("#userName").innerHTML = users.fname + " " + users.lname;
                    cloneContainer.querySelector("#userEmail").innerHTML = users.email;
                    cloneContainer.querySelector("#userjoinDate").innerHTML = users.joined_date;

                    if (users.usersStatus.value === "Deactive") {

                        cloneContainer.querySelector("#userStatus").classList = "badge inactive";
                        cloneContainer.querySelector("#userStatus").innerHTML = users.usersStatus.value;
                        cloneContainer.querySelector("#status-change-1").classList = "btn-action btn-activate";
                        cloneContainer.querySelector("#btn-name-1").textContent = "ACTIVATE";

                    } else {

                        cloneContainer.querySelector("#userStatus").classList = "badge active";
                        cloneContainer.querySelector("#userStatus").innerHTML = users.usersStatus.value;
                        cloneContainer.querySelector("#status-change-1").classList = "btn-action btn-deactivate";
                        cloneContainer.querySelector("#btn-name-1").textContent = "DEACTIVATE";


                    }

                    cloneContainer.querySelector("#status-change-1").addEventListener("click", (e) => {

                        changeStatus(users.uid);

                    });


                    mainContainer.appendChild(cloneContainer);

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

        if (response.status == 401) {

            Swal.fire({
                icon: "warning",
                title: "Oops...",
                text: "Please login"
            }).then(() => {

                window.location = "adminsignin.html";

            });

        }

    }

}

async function changeStatus(userId) {

    //console.log(userId);

    const response = await fetch("changeStatus?uid=" + userId);

    if (response.ok) {

        //console.log("ok");
        const json = await response.json();

        if (json.status) {

            //if status is true
            //console.log(json);

            if (json.message == "1") {

                Swal.fire({
                    icon: "success",
                    title: "Updated",
                    text: "User Status Updated Successfully"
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
    } else {

        if (response.status == 401) {

            Swal.fire({
                icon: "warning",
                title: "Oops...",
                text: "Please login"
            }).then(() => {

                window.location = "adminsignin.html";

            });

        }
    }

}
