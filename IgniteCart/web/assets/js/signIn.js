async  function SignIn() {

    // show loader    
    document.getElementById("loader").classList.remove("d-none");

    // get data from sign in textfield
    const Email = document.getElementById("email").value;
    const Password = document.getElementById("password").value;

    const Signin = {

        Email: Email,
        Password: Password

    };

    const signInJson = JSON.stringify(Signin);

    const response = await fetch(
            "SignIn",
            {
                method: "POST",
                body: signInJson,
                headers: {
                    "Content-Type": "application/json"
                }
            }

    );

    //hide loader
    document.getElementById("loader").classList.add("d-none");

    if (response.ok) {//success       

        const json = await response.json();

        if (json.status) { // if true

            if (json.message === "1") {

                Swal.fire({
                    icon: "warning",
                    title: "IgniteCartLk",
                    text: "Please verify your account first"

                }).then(() => {

                    window.location = "verifyaccount.html";

                });

            } else if (json.message == "2") {

                Swal.fire({
                    icon: "success",
                    title: "IgniteCartLk",
                    text: "Welcome ot IgniteCart"
                }).then(() => {

                    window.location = "index.html";

                });


            } else if (json.message == "3") {

                Swal.fire({
                    icon: "warning",
                    title: "IgniteCartLk",
                    text: "Your Account Is Suspend! Please contact admin to more details"
                });


            }

        } else {

            // if status is fail
            Swal.fire({
                icon: "warning",
                title: "IgniteCartLk",
                text: json.message
            });

        }

    } else {

        // if status is fail
        Swal.fire({
            icon: "warning",
            title: "IgniteCartLk",
            text: json.message
        });

    }

}