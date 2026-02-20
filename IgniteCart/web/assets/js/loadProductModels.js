var model;

async  function laodMBC(){
    
    const response = await fetch("ProductModelsLoad");
    
    if (response.ok){
        
        // if true
        
        const json = await  response.json();
        
        if (json.status){
            
            loadData("pcolor",json.colorList,"color_id","color_name");
            loadData("category",json.categoryList,"cat_id","cat_name");
            loadData("brand",json.brandList,"brand_id","brand_name");
            model = json.modelList;
            
            
        }
        
    }
    
}

function loadData (select,list,obId,obname) {
    
    const selectData = document.getElementById(select);
    
    list.forEach(item =>{
        
        const option = document.createElement("option");
        option.value = item[obId];
        option.innerHTML = item[obname];
        selectData.appendChild(option);
    });
    
}

function loadModel(){
    
    const brandID = document.getElementById("brand").value;

    const modelSelect = document.getElementById("modal");

    modelSelect.length = 1; 

    model.forEach(models =>{
        
        if (models.brand.brand_id == brandID){
            
            //if true
            
            const option = document.createElement("option");
            option.value = models.model_id;
            option.innerHTML = models.model_name;
            modelSelect.appendChild(option);
            
        }
        
    });
    
}
