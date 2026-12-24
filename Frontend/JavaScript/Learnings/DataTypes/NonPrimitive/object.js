/* Code1 */
let emp1 = {
    empId : 101,
    empName : "Kanha",
    empSal : 1.5
};
console.log(emp1);
console.log(typeof emp1);

let emp2 = emp1;
console.log(emp2);
console.log(typeof emp2);

emp2.empName = "Kanhiya";

console.log(emp1);
console.log(emp2);

/* Code2 */
let player1 = {

    jerNo : 18,
    playerName : "Kohli"
};
let player2 = player1;
let player3 = {
    
    jerNo : 18,
    playerName : "Kohli"
};
console.log(player1 == player2);
console.log(player1 == player3);

/*Code3 */
let str1 = "Kanha";
let str2 = "Kanha";
str2 = "Rahul";
console.log(str1);
console.log(str2);
// %DebugPrint(str1);
// %DebugPrint(str2);
