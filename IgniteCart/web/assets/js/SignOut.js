async  function signOut () {   
    
    const response = await fetch("SignOut");
    
    if (response.ok){
        
        // if true
        
        const json = await response.json();
        
        if (json.status){
            
            window.location = "signin.html";
            
        }else{
            
            window.location.reload();
            
        }
        
    }else{
        
        console.log("Logout failed");
        
    }
    
}