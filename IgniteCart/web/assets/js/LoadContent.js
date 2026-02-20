function loadHeader(){

const data = `<div class="col-12">

                    <div class="row">

                        <div class="col-12 bg-light bg-opacity-75 rounded-bottom-4 border-bottom border-danger">

                            <div class="row">

                                <div class="col-12">

                                    <div class="row p-1">

                                        <div class="col-12">

                                            <div
                                                class="row justify-content-center justify-content-lg-between align-items-center">

                                                <!-- logo -->

                                                <div class="col-3 col-md-1 col-lg-1">

                                                    <img src="assets/images/logo.svg" style="height: 70px;" />

                                                    <!-- <span class="fw-bold">IgniteCart</span> -->

                                                </div>

                                                <!-- logo -->

                                                <!-- middlecontent -->

                                                <div class="col-12 col-md-9 col-lg-9 mt-2 mt-lg-0">

                                                    <div class="row justify-content-center justify-content-lg-end">

                                                        <div class="col-4 col-lg-2">

                                                            <a href="index.html"
                                                               class="fw-bold link-dark text-decoration-none headerbtn">Go
                                                                To Home</a>

                                                        </div>

                                                        <div class="col-4 col-lg-2">

                                                            <a href="#"
                                                               class="fw-bold link-dark text-decoration-none headerbtn">About
                                                                Us</a>

                                                        </div>

                                                        <div class="col-3 col-lg-2">

                                                            <a href="#"class="fw-bold link-dark text-decoration-none headerbtn">Contact Us</a>

                                                        </div>

                                                        <div class="d-none d-lg-block col-2 col-md-2"><a href="cart.html"
                                                                                                         class="fw-bold link-dark text-decoration-none position-relative"><i
                                                                    class="fs-3 fa-solid fa-cart-shopping fa-beat"></i></a>

                                                            <span
                                                                class="position-absolute translate-middle badge rounded-pill bg-danger">

                                                                <span class="visually-hidden">unread messages</span>

                                                            </span>

                                                        </div>

                                                    </div>

                                                </div>

                                                <!-- middlecontent -->

                                                <!-- userprofileicon -->

                                                <div class="col-2 col-md-1 col-lg-1 mt-2 mt-lg-0">

                                                    <img src="assets/images/user_profile.svg"
                                                         style="height: 55px; width: 55px; border-radius: 150px;">

                                                </div>

                                                <!-- userprofileicon -->

                                                <!-- dropdown -->

                                                <div class="col-2 col-md-1 col-lg-1 mt-3 mt-lg-0">

                                                    <div class="dropdown">

                                                        <i class="fa-solid fa-user fs-4 uidropdown" type="button" data-bs-toggle="dropdown" aria-expanded="false"></i>

                                                        <ul class="dropdown-menu">

                                                            <!-- userprofileimg -->

                                                            <div class="col-12 p-1">

                                                                <div class="row align-items-center ms-1">

                                                                    <div class="col-12">

                                                                        <img src="assets/images/logo.svg" class="rounded-5"
                                                                             style="height: 30px;" />
                                                                        <span class="fw-bold">IgniteCart</span>

                                                                    </div>

                                                                </div>

                                                            </div>

                                                            <!-- userprofileimg -->

                                                            <div class="col-12 bg-warning">

                                                                <li><a class="dropdown-item" href="userprofile.html"><i class="fa-regular fa-user fa-beat"></i>&nbsp;&nbsp;&nbsp;User Profile</a></li>

                                                                <li><a class="dropdown-item" href="allproducts.html"><i class="fa-solid fa-box-archive fa-beat-fade"></i>&nbsp;&nbsp;&nbsp;Products</a></li>                                                              

                                                                <div class="col-10 offset-1">

                                                                    <hr />

                                                                </div>

                                                                <!-- cart -->

                                                                <li><a class="dropdown-item" href="cart.html"><i class="fa-solid fa-cart-shopping fa-flip"></i>
                                                                        &nbsp;&nbsp;&nbsp;My Cart</a>
                                                                </li>

                                                                <!-- cart -->

                                                                <li><a class="dropdown-item" href="purchaisedHistory.html"><i class="fa-solid fa-wallet fa-beat"></i></i>&nbsp;&nbsp;&nbsp;purchaised History</a></li>                                                               

                                                                <div class="col-10 offset-1">

                                                                    <hr />

                                                                </div>

                                                                <li><a class="dropdown-item"><i class="fa-regular fa-address-book fa-shake"></i>&nbsp;&nbsp;&nbsp;Contact Admin</a></li>

                                                                <div class="col-10 offset-1">

                                                                    <hr />

                                                                </div>                

                                                                        <li><a href="signup.html" class="dropdown-item mt-1 mb-2"><i class="fa-solid fa-arrow-right-from-bracket fa-beat" id="accountButton"></i>&nbsp;&nbsp;&nbsp;Create Account</a></li>

                                                            </div>

                                                        </ul>

                                                    </div>

                                                </div>

                                                <!-- dropdown -->

                                            </div>

                                        </div>

                                    </div>

                                </div>

                            </div>

                        </div>

                    </div>

                </div>`;
        document.querySelector("nav").innerHTML = data;
}

function loadFooter(){

const data = `<div class="bg-light bg-opacity-75 border-black border-top rounded-top-3 text-black-10 pt-4 pb-5">

                    <div class="col-12 text-md-start p-1">

                        <div class="row text-sm-center text-md-start">

                            <div class="col-12 col-md-3 col-lg-3 mx-auto mt-3">

                                <h4 class="text-dark mb-4">IgniteCart.Lk</h4>

                                <p>

                                    IgniteCart.Lk is the world most populer online shoping.
                                    We are always here to Help you.

                                </p>

                            </div>


                            <div class="col-12 col-md-3 col-lg-3 mx-auto mt-3">

                                <span>&copy;2025
                                    | IgniteCart.LK
                                </span>

                                <p>Designed & Developed By <b>Life Systems (PVT) LTD &trade;</b></p>

                            </div>

                            <div class="col-12 col-lg-3 col-md-3 mx-auto mt-3">

                                <div class="row text-sm-center">

                                    <p class="fs-5 fw-bold">Stay connected with us</p>

                                    <ul class="list-unstyled list-inline">

                                        <li class="list-inline-item">

                                            <p><a href="#" class="form-floating text-dark"><i class="bi bi-facebook me-2"
                                                                                              title="Facebook" style="font-size: 25px;"></i></a></p>

                                        </li>

                                        <li class="list-inline-item">

                                            <p><a href="#" class="form-floating text-dark"><i class="bi bi-whatsapp me-2"
                                                                                              title="Whatsapp" style="font-size: 25px;"></i></a></p>

                                        </li>

                                        <li class="list-inline-item">

                                            <p><a href="#" class="form-floating text-dark"><i class="bi bi-messenger me-2"
                                                                                              title="Messenger" style="font-size: 25px;"></i></a></p>

                                        </li>

                                        <li class="list-inline-item">

                                            <p><a href="#" class="form-floating text-dark"><i class="bi bi-instagram me-2"
                                                                                              title="Instagram" style="font-size: 25px;"></i></a></p>

                                        </li>

                                        <li class="list-inline-item">

                                            <p><a href="#" class="form-floating text-dark"><i class="bi bi-google me-2"
                                                                                              title="Instagram" style="font-size: 25px;"></i></a></p>

                                        </li>

                                    </ul>

                                </div>

                            </div>

                            <div class="col-12 col-lg-3 col-md-3 mx-auto mt-3">

                                <h5 class="text-dark fw-bold mb-4">Contact Us</h5>

                                <p><i class="bi bi-house-fill" style="font-size: 20px;"></i> Mandaram Nuwara 110, Sri Lanka
                                </p>
                                <p><i class="bi bi-envelope-at-fill" style="font-size: 20px;"></i> ignitecart@gmail.com</p>
                                <p><i class="bi bi-phone-vibrate-fill" style="font-size: 20px;"></i> +94 112 456 780</p>
                                <p><i class="bi bi-printer-fill" style="font-size: 20px;"></i> +94 112 456 781</p>

                            </div>

                        </div>

                        <hr />

                        <div class="row text-sm-center text-md-start">

                            <div class="col -12 col-md-3 col-lg-3 mx-auto mt-3">

                                <span class="fw-bold">Safe Payment&nbsp;<i class="bi bi-credit-card-2-back"></i></span>

                                <p class="mt-2">Pay with the world's most popular and secure payment methods.</p>

                            </div>

                            <div class="col-12 col-lg-3 col-md-3 mx-auto mt-3">

                                <span class="fw-bold">Worldwide Shipping&nbsp;<i class="bi bi-truck"></i></span>

                                <p class="mt-2">We ship over 200 countries and regions, and we have world best shipping
                                    methods.</p>

                            </div>

                            <div class="col-12 col-lg-3 col-md-3 mx-auto mt-3">

                                <span class="fw-bold">Shop with confidence&nbsp;<i class="bi bi-shield-check"></i></span>

                                <p class="mt-2">Our Buyer Protection Policy covers your entire purchase journey.</p>

                            </div>

                            <div class="col-12 col-lg-3 col-md-3 mx-auto mt-3">

                                <span class="fw-bold">Great value&nbsp;<i class="bi bi-coin"></i></span>

                                <p class="mt-2">We offer competitive prices on over 100 million items.</p>

                            </div>

                        </div>

                    </div>

                </div>`;
        document.querySelector("footer").innerHTML = data;
}

loadHeader();
        loadFooter();