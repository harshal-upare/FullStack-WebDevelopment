/* Hosting & TDZ-Temporial Dead Zone */

/* console.log(x); //undefined
var x = 10;
console.log(x);
//Internally makes var delecration global var x; --> prints --> x = 10; ---> prints */


/* console.log(y); // ReferenceError: Cannot access 'y' before initialization
let y = 20; //that's why it was introduced  and this is followed through entire code make sure we have problem in below code ???when we write entire function and run all together
console.log(y); */




/*let  z = 30;
{
    console.log(z); //ReferenceError: Cannot access 'z' before initialization
    let z = 20;
}
console.log(z); */
/* let here might try for memory management and it work differenetly that's why it was introduced ******Gives Priority to self scope***** */

/* function demo() {
    console.log(x); //ReferenceError: x is not defined
}
demo(); */ 
/* function memo() {
    console.log(x); //ReferenceError: Cannot access 'x' before initialization
    let x = 50;
}
memo(); */
/* function nemo() {
    console.log(x);
} //The Hole TDZ Gap
let x = 50;
nemo(); */

/* console.log(x); //ReferenceError: Cannot access 'x' before initialization
const x = 10; */
