async  function verifyAccount() {

    //display preloader
    document.getElementById("loader").classList.remove("d-none");

    const verification = document.getElementById("vcode").value;

    const verificationCode = {

        verificationCode: verification

    };

    // create fetch for snd da to controller

    const verificationJson = JSON.stringify(verificationCode);

    const response = await fetch(
            "VerifyAccount",
            {

                method: "POST",
                body: verificationJson,
                header: {
                    "Content-type": "application/json"
                }

            }

    );

    //hide preloader
    document.getElementById("loader").classList.add("d-none");

    if (response.ok) {

        const json = await response.json();

        if (json.status) {

            //if true            
            window.location = "index.html";

        } else {

            //if false

            if (json.message === "1") {

                window.location = "signup.html";

            } else {

                //animation

                document.getElementById("msgdiv").classList.remove("d-none");
                document.getElementById("msgdiv").offsetWidth;
                document.getElementById("msgdiv").classList.add("magictime", "puffIn");
                document.getElementById("msg").innerHTML = json.message;

            }

        }
        

    } else {

        //animation

        document.getElementById("msgdiv").classList.remove("d-none puffOut");
        document.getElementById("msgdiv").offsetWidth;
        document.getElementById("msgdiv").classList.add("magictime", "puffOut");
        document.getElementById("msg").innerHTML = json.message;

    }

}