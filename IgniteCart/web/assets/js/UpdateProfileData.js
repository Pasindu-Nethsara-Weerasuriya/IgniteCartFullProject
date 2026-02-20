async  function UpdateProfileData() {

    document.getElementById("loader").classList.remove("d-none");

    const fname = document.getElementById("fname").value;
    const lname = document.getElementById("lname").value;
    const email = document.getElementById("email").value;
    const mobile = document.getElementById("mobile").value;
    const line1 = document.getElementById("line1").value;
    const line2 = document.getElementById("line2").value;
    const province = document.getElementById("province").value;
    const district = document.getElementById("district").value;
    const city = document.getElementById("city").value;
    const postalCode = document.getElementById("postalCode").value;

    const updateDataObject = {

        fname: fname,
        lname: lname,
        email: email,
        mobile: mobile,
        line1: line1,
        line2: line2,
        province: province,
        district: district,
        city: city,
        postalcode: postalCode

    };

    const updateJson = JSON.stringify(updateDataObject);

    const response = await fetch(
            "LoadUserData",
            {
                method: "PUT",
                headers: {

                    "Content-Type": "application/json"

                },
                body: updateJson
            }

    );

    document.getElementById("loader").classList.add("d-none");

    if (response.ok) {

        const json = await response.json();

        if (json.status) {

            if (json.message == "1") {

                Swal.fire({
                    icon: "success",
                    title: "IgniteCartLk",
                    text: "user profile is updated"
                }).then(() => {

                    window.location.reload();

                });

            } else if (json.message == "2") {

                Swal.fire({
                    icon: "success",
                    title: "IgniteCartLk...",
                    text: "Address update successfully"
                }).then(() => {

                    window.location.reload();

                });
            }

        } else {

            document.getElementById("msgdiv").classList.remove("d-none");
            document.getElementById("msgdiv").offsetWidth;
            document.getElementById("msgdiv").classList.add("magictime", "tinRightIn");
            document.getElementById("msg").innerHTML = "Please try again";


        }

    } else {

        document.getElementById("msgdiv").classList.remove("d-none");
        document.getElementById("msgdiv").offsetWidth;
        document.getElementById("msgdiv").classList.add("magictime", "tinRightIn");
        document.getElementById("msg").innerHTML = "Please try again";

    }

}