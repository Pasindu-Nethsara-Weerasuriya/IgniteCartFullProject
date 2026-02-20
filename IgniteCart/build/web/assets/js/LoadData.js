//load all data in one time(in onchange) using this function
async function loadData() {

    //wait few minutes till the load district and city data for load details

    await loadAdData();
    await loadUserData();
}

//create globle variables to load district and city

var District;

var City;

async  function loadAdData() {

    //console.log("Ok");

    const response = await fetch("loadAdData");

    if (response.ok) {

        const json = await  response.json();

        if (json.status) { // if status is true

            //const selectProvince = document.getElementById("province");

            //json.provinceList.forEach(province=>{

            //let option = document.createElement("option");
            //option.value = province.province_id;
            //option.innerHTML = province.province_name;
            //selectProvince.appendChild(option);

            //});
            loadComponentData("province", json.provinceList, "province_id", "province_name");
            District = json.districtList;
            //console.log(District);
            //loadComponentData("district",json.districtList,"district_id","district_name");
            City = json.cityList;
            //loadComponentData("city",json.cityList,"city_id","city_name");

        }

    }

}

//op id = select tag id

// acces all the data using one
function loadComponentData(opID, list, IDdata, iHTML) {

    const select = document.getElementById(opID);

    list.forEach(data => {

        const option = document.createElement("option");
        option.value = data[IDdata];
        option.innerHTML = data[iHTML];
        select.appendChild(option);

    });

}

function loadDistrict() {

    const provinceId = document.getElementById("province").value;

    //console.log(provinceId);

    const districtSelect = document.getElementById("district");

    districtSelect.length = 1;

    District.forEach(district => {

        if (district.province.province_id == provinceId) {

            //console.log(district);

            const option = document.createElement("option");
            option.value = district.district_id;
            option.innerHTML = district.district_name;
            districtSelect.appendChild(option);

        }

    });

}

function loadCity() {

    const districtId = document.getElementById("district").value;

    const citySelect = document.getElementById("city");

    citySelect.length = 1;

    City.forEach(city => {

        if (city.district.district_id == districtId) {

            const option = document.createElement("option");

            option.value = city.city_id;

            option.innerHTML = city.city_name;

            citySelect.appendChild(option);

        }

    });

}

// load the user data
async  function loadUserData() {

    const response = await fetch("LoadUserData");

    if (response.ok) {

        const json = await response.json();

        if (json.status) {

            //console.log(json);

            //if status is true

            if (json.status == null) {

                Swal.fire({
                    icon: "info",
                    title: "Oops...",
                    text: "Something went wrong!Try again later"
                });

            } else {

                document.getElementById("fname").value = json.fname;
                document.getElementById("lname").value = json.lname;
                document.getElementById("email").value = json.email;
                document.getElementById("password").value = json.password;
                document.getElementById("mobile").value = json.mobile;
                document.getElementById("regDate").value = json.registeredDate;

                // set user name and email
                document.getElementById("username").innerHTML = `Welcome ${json.fname} ${json.lname}`;
                document.getElementById("profileemail").innerHTML = `${json.email}`;

                if (json.addressList == null) {

                    Swal.fire({
                        icon: "info",
                        title: "Oops...",
                        text: "Please Update your address"
                    });

                } else {

                    json.addressList.forEach(address => {

                        document.getElementById("line1").value = address.line1;
                        document.getElementById("line2").value = address.line2;
                        //console.log(cityId);               
                        document.getElementById("postalCode").value = address.postal_code;

                    });

                    const  provinceId = JSON.parse(json.province);
                    const  districtId = JSON.parse(json.district);
                    const  address = json.addressList[0];
                    const cityId = address.city.city_id;

                    //console.log(districtId);

                    document.getElementById("province").value = parseInt(provinceId.province_id);
                    //console.log("pid"+provinceId.province_id);
                    //console.log("dis"+districtId.district_id);
                    //console.log(json);

                    //set the length 1 before load the data to select
                    document.getElementById("district").length = 1;

                    loadDistrict();

                    document.getElementById("district").value = parseInt(districtId.district_id);

                    //set the lenght before load the data to select
                    document.getElementById("city").length = 1;

                    loadCity();

                    document.getElementById("city").value = parseInt(cityId);
                    
                }

            }

        }

    }

}
