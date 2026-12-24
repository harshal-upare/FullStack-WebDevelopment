//"use strict"
//Its Immutable and it follows proper SCP
let str1 = "Rahul";
console.log(str1);
console.log(typeof str1);
console.log(str1.length);
console.log(str1[0]); //but its string there is no kind of char in js
console.log(str1[7]); //undefined 

//Incase of use strict else it will work
str1[0] = "H"; //TypeError: Cannot assign to read only property '0' of string 'Rahul' 
console.log(str1); //Rahul
/* 
 String dont change or even dont giv error 
 for changing any character of string 
 as there is no such kind of character in javascript in js all is string only 
 and its immutable 
 but we can assign entire string to another variable */ 

let str2 = "20";
console.log(str2);
console.log(typeof str2);