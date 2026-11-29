// Recognizer for JavaScript floating-point literals, built from a state diagram.
//
// Usage:  node float.js            runs the built-in tests
//         node float.js 3.14       checks one string

const isDigit = (c) => c >= "0" && c <= "9";
const isExp = (c) => c === "e" || c === "E";
const isSign = (c) => c === "+" || c === "-";

const ACCEPTING = new Set(["q4", "q7"]);

// One call = one arrow in the state diagram.
function nextState(state, c) {
  switch (state) {
    case "q0": // start
      if (c === "0") return "q1";
      if (isDigit(c)) return "q2";
      if (c === ".") return "q3";
      break;
    case "q1": // integer part is 0
      if (c === ".") return "q4";
      if (isExp(c)) return "q5";
      break;
    case "q2": // integer part starts with 1-9
      if (isDigit(c)) return "q2";
      if (c === ".") return "q4";
      if (isExp(c)) return "q5";
      break;
    case "q3": // leading dot, a digit is required
      if (isDigit(c)) return "q4";
      break;
    case "q4": // fraction (accepting)
      if (isDigit(c)) return "q4";
      if (isExp(c)) return "q5";
      break;
    case "q5": // just read e or E
      if (isSign(c)) return "q6";
      if (isDigit(c)) return "q7";
      break;
    case "q6": // just read the exponent sign
      if (isDigit(c)) return "q7";
      break;
    case "q7": // exponent digits (accepting)
      if (isDigit(c)) return "q7";
      break;
  }
  return "reject";
}

function isFloatLiteral(text) {
  let state = "q0";
  for (const c of text) {
    state = nextState(state, c);
    if (state === "reject") return false;
  }
  return ACCEPTING.has(state);
}

const tests = [
  ["3.14", true],
  ["0.5", true],
  ["10.", true],
  [".75", true],
  ["6e23", true],
  ["0e0", true],
  ["1.5E-10", true],
  [".2e+8", true],
  ["7.e3", true],
  ["", false],
  ["42", false],
  [".", false],
  ["05.5", false],
  ["1.2.3", false],
  [".e5", false],
  ["e5", false],
  ["1e", false],
  ["1e+", false],
  ["-1.5", false],
  ["3.14abc", false],
];

function runTests() {
  let passed = 0;
  for (const [input, expected] of tests) {
    const result = isFloatLiteral(input);
    const ok = result === expected;
    if (ok) passed++;
    console.log(
      `${JSON.stringify(input).padEnd(12)}${result ? "ACCEPTED" : "REJECTED"}  ${ok ? "PASS" : "FAIL"}`
    );
  }
  console.log(`\n${passed} of ${tests.length} tests passed`);
  if (passed !== tests.length) process.exitCode = 1;
}

const input = process.argv[2];
if (input === undefined) {
  runTests();
} else {
  console.log(isFloatLiteral(input) ? "ACCEPTED" : "REJECTED");
}
