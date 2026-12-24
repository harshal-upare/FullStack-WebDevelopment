let str1 = "Kanha"; 
let str2 = "Kanha";
/* %DebugPrint(str1);
%DebugPrint(str2); */
//str1 and str2 points same object

let str3 = Symbol("Kanha");
let str4 = Symbol("Kanha");
/* %DebugPrint(str3);
%DebugPrint(str4); */
//str3 and str4 points differnt 2 object  as symbol provide unique address for each object

let student1 = {
    //normal local variable are used if want to use outer space variable then we should use []
    str3 : 123,
    str4 : 123
};
console.log(student1)

let student2 = {
    //here both are unique 
    [str3] : 123,
    [str4] : 123
};
console.log(student2)

let student3 = {
    //here both looks at same object so the key should be from unique address so, its is repleaced with later value like java map
    [str1] : 123,
    [str2] : 111
};
console.log(student3)