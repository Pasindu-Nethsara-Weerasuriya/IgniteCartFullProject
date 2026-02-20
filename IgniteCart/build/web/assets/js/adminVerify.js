async  function adminVerify() {

    const Veriication = document.getElementById("vcode").value;

    const verifyCode = {

        Vcode: Veriication

    };

    const verificationJSON = JSON.stringify(verifyCode);

    const response = await fetch(
            "AdminVerifyAccount",
            {
                method: "POST",
                headers: {
                    "Content-Type": "application/json"
                },
                body: verificationJSON
            }

    );

    if (response.ok) {

        //console.log("Ok");

        const json = await response.json();

        if (json.status) {

            //if status is true

            if (json.message === "2") {

                Swal.fire({

                    icon: "success",
                    title: "Verification Process",
                    text: "Admin verification is success"

                }).then(() => {

                    window.location = "adminpannel.html";

                });

            }

        } else if (json.message === "1") {

            Swal.fire({

                icon: "warning",
                title: "Verification Process",
                text: "Invalid details, please login again"

            }).then(()=>{
                
                window.location = "adminsignin.html";
                
            });

        } else if (json.message === "3") {

            Swal.fire({

                icon: "error",
                title: "Verification Process",
                text: "Invalid Credentials"

            });

        }

    }

}