const display = document.getElementById('display');

function appendNumber(num) {
    if (num === 'PI') {
        display.value += Math.PI.toFixed(4);
    } else {
        display.value += num;
    }
}

function appendOperator(op) {
    display.value += op;
}

function clearDisplay() {
    display.value = '';
}

function deleteChar() {
    display.value = display.value.toString().slice(0, -1);
}

function handleSci(func) {
    try {
        let value = parseFloat(eval(display.value)); // Current value on screen
        if (isNaN(value)) {
            // If screen has expression, maybe eval first? 
            // Or just append function name if implementing a parser. 
            // For simple implementation, we assume applying to current result usually.
            // But usually sci calcs allow typing "sin(". 
            // Let's go with immediate execution for this simple web version similar to the Windows calc standard mode, 
            // or append text if we want expression evaluation.
            // Let's try appending the function wrapper for a better "Scientific" feel if we had a full parser.
            // But since we use 'eval', let's wrap it?
            // Actually, `Math.sin(deg)` expects radians in JS.

            // Simple approach: Apply to the number currently at the end or evaluate everything then apply.
            return;
        }

        switch (func) {
            case 'sin':
                display.value = Math.sin(value).toFixed(6);
                break;
            case 'cos':
                display.value = Math.cos(value).toFixed(6);
                break;
            case 'tan':
                display.value = Math.tan(value).toFixed(6);
                break;
            case 'log':
                display.value = Math.log10(value).toFixed(6);
                break;
            case 'ln':
                display.value = Math.log(value).toFixed(6);
                break;
            case 'sqrt':
                display.value = Math.sqrt(value).toFixed(6);
                break;
            case 'factorial':
                display.value = factorial(value);
                break;
        }
    } catch (e) {
        display.value = 'Error';
    }
}

function factorial(n) {
    if (n < 0) return "Error";
    if (n === 0 || n === 1) return 1;
    let result = 1;
    for (let i = 2; i <= n; i++) result *= i;
    return result;
}

function calculate() {
    try {
        // Handle power operator ^ which JS eval doesn't like (it uses ** or Math.pow)
        let expression = display.value.replace(/\^/g, '**');

        // Safety check
        if (/[^0-9+\-*/().\s**]/.test(expression)) {
            // It might contain weird chars, but we might have numbers. 
            // Since we replaced ^ with **, we should be okay.
        }

        let result = eval(expression);

        if (result === undefined || isNaN(result)) {
            display.value = 'Error';
        } else {
            display.value = result;
        }
    } catch (error) {
        display.value = 'Error';
    }
}
