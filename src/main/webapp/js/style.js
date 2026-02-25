/**
 * style.js - External JavaScript for Company Registration
 */

// 1. Function to Update States
window.updateStates = function() {
    var selectedCountry = document.getElementById("countryId").value;
    var stateDropdown = document.getElementById("stateId");
    var cityDropdown = document.getElementById("cityId");

    // Clear existing options
    stateDropdown.options.length = 1; 
    cityDropdown.options.length = 1;  

    // Check if master data 'allStates' exists
    if (typeof allStates !== 'undefined') {
        allStates.forEach(function(state) {
            if (state.parent.trim() === selectedCountry.trim()) {
                var opt = document.createElement("option");
                opt.value = state.val;
                opt.text = state.text;
                stateDropdown.add(opt);
            }
        });
    }
};

// 2. Function to Update Cities
window.updateCities = function() {
    var selectedState = document.getElementById("stateId").value;
    var cityDropdown = document.getElementById("cityId");

    cityDropdown.options.length = 1; 

    if (typeof allCities !== 'undefined') {
        allCities.forEach(function(city) {
            if (city.parent.trim() === selectedState.trim()) {
                var opt = document.createElement("option");
                opt.value = city.val;
                opt.text = city.text;
                cityDropdown.add(opt);
            }
        });
    }
};

// 3. Validation Fail hone par data wapas dikhane ke liye logic
window.addEventListener('load', function() {
    var countryVal = document.getElementById("countryId").value;
    if (countryVal) {
        window.updateStates();
        // Controller se aayi value ko set karne ka logic (optional)
    }
});