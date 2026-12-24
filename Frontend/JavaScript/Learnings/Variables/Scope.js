/* Scope - 1.Block Scope 2.Function Scope */

/*--- Block Scope --- */

/* var x = 10; 
{
    console.log(x);
}
console.log(x); */
//------------
/* {
    var x = 20; //var don't consider blockscope / Ignores block scope
    console.log(x);
}
console.log(x); */
//-------------
/* {
    let x = 30; // let follows block scope
    console.log(x);
}
console.log(x); //ReferenceError: x is not defined */
//-------------
/* {
    const x = 40; // const follows block scope
    console.log(x);
}
console.log(x); //ReferenceError: x is not defined */
//--------------

/*Function Scope */

/* function add() {
    var x = 10; //var follows function scope
    console.log(x);
}
add(x);
console.log(x); //ReferenceError: x is not defined */
//-----------------
// Similarlly let and const do follow function scope

