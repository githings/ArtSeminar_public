
/* input placeholder animation*/
const inputBoxes = document.querySelectorAll('input[type="text"], input[type="password"]');

inputBoxes.forEach(v =>  v.addEventListener("blur", (e) => {
    console.log("인풋박스에 값:" + e.target.value )
    // e.target.validity.badInput 는  number type 검사를 위함.
    if (e.target.value || e.target.validity.badInput ) {
        e.target.nextElementSibling.classList.add('focused-label')
    } else {
        e.target.nextElementSibling.classList.remove('focused-label')
    }
}))



/* check submit form validation */
const form = document.querySelector('form');
const idInput = document.querySelector('input[name="username"]');
const passwordInput = document.querySelector('input[name="password"]');
// const submitBtn = document.querySelector('button[type="submit"]');

idInput.focus()