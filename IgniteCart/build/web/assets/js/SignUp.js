async function signup() {

    //load preloader
    document.getElementById("loader").classList.remove("d-none");

    const fname = document.getElementById("fname").value;
    const lname = document.getElementById("lname").value;
    const email = document.getElementById("email").value;
    const password = document.getElementById("password").value;
    const mobile = document.getElementById("mobile").value;

    //create user js object

    const user = {

        firstName: fname,
        lastName: lname,
        email: email,
        password: password,
        mobile: mobile

    };

    const userJson = JSON.stringify(user);

    const response = await fetch(
            "SignUp",
            {

                method: "POST",
                body: userJson,
                headers: {
                    "Content-Type": "application/json"
                }

            }

    );

    //check the response is ok

    //hide preloader    
    document.getElementById("loader").classList.add("d-none");

    if (response.ok) {

        const json = await response.json();

        if (json.status) { // if true

            if (json.message == "1") {

                Swal.fire({
                    icon: "success",
                    title: "IgniteCartLk",
                    text: "Registration Success!"
                }).then(() => {

                    window.location = "verifyaccount.html";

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