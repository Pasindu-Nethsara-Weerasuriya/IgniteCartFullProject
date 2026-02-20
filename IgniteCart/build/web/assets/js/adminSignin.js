async  function adminsignin() {

    //show loader
    document.getElementById("loader").classList.remove("d-none");
    
    const email = document.getElementById("email").value;
    const password = document.getElementById("password").value;

    //console.log(email);
    //console.log(password);

    const signinAdmin = {

        Email: email,
        Password: password

    };

    const signInJson = JSON.stringify(signinAdmin);

    const response = await fetch(
            "AdminSignin",
            {
                method: "POST",
                body: signInJson,
                header: {
                    "Content-Type": "application/json"
                }
            }
    );

    //hide loader
    document.getElementById("loader").classList.add("d-none");

    if (response.ok) {

        //console.log(response);

        const json = await response.json();

        if (json.status) {

            //if true

            if (json.message === "Success") {

                Swal.fire({
                    icon: "success",
                    title: "Verification Send",
                    text: "Please check your email address"
                }).then(() => {

                    window.location = "adminVerification.html";

                });


            }

        } else if (json.message === "1") {

            Swal.fire({
                icon: "warning",
                title: "Missing Details",
                text: "Please enter email address"
            });

        } else if (json.message === "2") {

            Swal.fire({
                icon: "warning",
                title: "Invalid Details",
                text: "Please enter valid email address"
            });

        } else if (json.message === "3") {

            Swal.fire({
                icon: "warning",
                title: "Missing Details",
                text: "Please enter password"
            });

        } else if (json.message === "4") {

            Swal.fire({
                icon: "warning",
                title: "Invalid Details",
                text: "Please enter valid password"
            });

        } else if (json.message === "5") {

            Swal.fire({
                icon: "error",
                title: "Who Are You ?",
                text: "unauthorized Login"
            });

        }
    }

}