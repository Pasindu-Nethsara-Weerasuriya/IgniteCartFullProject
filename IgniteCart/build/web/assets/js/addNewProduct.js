async  function addProduct() {

    const categoryId = document.getElementById("category").value;
    const brandId = document.getElementById("brand").value;
    const modelId = document.getElementById("modal").value;
    const title = document.getElementById("title").value;

    let Conditions = 0;

    if (document.getElementById("b").checked) {

        Conditions = 1; //brand new

    } else if (document.getElementById("u").checked) {

        Conditions = 2;

    }

    const colorId = document.getElementById("pcolor").value;
    const qty = document.getElementById("qty").value;
    const price = document.getElementById("cost").value;
    const discount = document.getElementById("dicsountpres").value;
    const warranty = document.getElementById("warranty").value;
    const rpolicy = document.getElementById("retpolicy").value;
    const description = document.getElementById("desc").value;

    //images
    const image1 = document.getElementById("img1").files[0];
    const image2 = document.getElementById("img2").files[0];
    const image3 = document.getElementById("img3").files[0];

    //console.log(categoryId);
    //console.log(brandId);
    //console.log(modelId);
    //console.log(title);
    //console.log(Conditions);
    //console.log(colorId);
    //console.log(qty);
    //console.log(price);
    //console.log(discount);
    //console.log(warranty);
    //console.log(rpolicy);
    //console.log(description);


    const form = new FormData();

    form.append("catId", categoryId);
    form.append("brandId", brandId);
    form.append("modelId", modelId);
    form.append("title", title);
    form.append("conditionId", Conditions);
    form.append("colorId", colorId);
    form.append("qty", qty);
    form.append("cost", price);
    form.append("discount", discount);
    form.append("warranty", warranty);
    form.append("rPolicy", rpolicy);
    form.append("description", description);

    form.append("image1", image1);
    form.append("image2", image2);
    form.append("image3", image3);

    const response = await fetch(
            "AddNewProduct",
            {
                method: "POST",
                body: form
            }

    );

    if (response.ok) {

        const json = await response.json();

        if (json.status) {

            Swal.fire({
                icon: "success",
                title: "Success",
                text: "Product Save Success"
            });

            //reset the fields
            document.getElementById("category").value = 0;
            document.getElementById("brand").value = 0;
            document.getElementById("modal").value = 0;
            document.getElementById("title").value = "";
            Conditions = 1;
            document.getElementById("pcolor").value = 0;
            document.getElementById("qty").value = "";
            document.getElementById("cost").value = "";
            document.getElementById("dicsountpres").value = "";
            document.getElementById("warranty").value = "";
            document.getElementById("retpolicy").value = "";
            document.getElementById("desc").value = "";

            //images
            document.getElementById("img1").value = 0;
            document.getElementById("img2").value = 0;
            document.getElementById("img3").value = 0;

        } else {

            Swal.fire({
                icon: "warning",
                title: "Warning",
                text: json.message
            });

        }

    }

}

// add new category

async function newCategory() {

    //console.log("ok");

    const ncat = document.getElementById("ncategory").value;

    const newCategory = {

        Category: ncat

    };

    const categoryJson = JSON.stringify(newCategory);

    const response = await fetch(
            "AddNewCategory",
            {
                method: "POST",
                headers: {

                    "Content-Type": "application/json"

                },

                body: categoryJson

            }

    );

    if (response.ok) {

        //console.log("ok");

        const json = await response.json();

        if (json.status) {

            //if true

            Swal.fire({
                icon: "success",
                title: "Success",
                text: "New Category added successfully"
            });

            document.getElementById("ncategory").value = "";

        } else {

            Swal.fire({
                icon: "warning",
                title: "Warning",
                text: json.message
            });

        }

    }

}

async  function newBrand() {

    const NBrand = document.getElementById("nbrand").value;

    const NewBrand = {

        Brand: NBrand

    };

    const BrandJson = JSON.stringify(NewBrand);

    const response = await fetch(
            "AddNewBrand",
            {
                method: "POST",
                headers: {
                    "Content-Type": "application/json"
                },
                body: BrandJson
            }

    );

    if (response.ok) {

        //if response is ok

        const json = await response.json();

        if (json.status) {

            Swal.fire({
                icon: "success",
                title: "Success",
                text: "New Brand added successfully"
            });

            document.getElementById("nbrand").value = "";

        } else {

            Swal.fire({
                icon: "warning",
                title: "Warning",
                text: json.message
            });

        }

    }

}

async  function newModel() {

    const NModel = document.getElementById("nmodal").value;

    const slectedBrand = document.getElementById("brand").value;

    //console.log(NModel);
    //console.log(slectedBrand);

    const nmodel = {

        NewModel: NModel,
        selectedbrand: slectedBrand

    };

    const modelJson = JSON.stringify(nmodel);

    const response = await fetch(
            "AddNewModel",
            {
                method: "POST",
                headers: {

                    "Content-Type": "applicaton/json"

                },

                body: modelJson
            }

    );

    if (response.ok) {

        const json = await response.json();

        if (json.status) {

            Swal.fire({
                icon: "success",
                title: "Success",
                text: "New Model added successfully"
            });
            
            document.getElementById("nmodal").value = "";
            document.getElementById("brand").value = 0;

        }else{
            
            Swal.fire({
                icon: "warning",
                title: "warning",
                text: json.message
            });
            
        }

    }

}
