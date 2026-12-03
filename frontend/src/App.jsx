import { useState } from "react";

function App() {
  const [text, setText] = useState("");
  const [result, setResult] = useState("");
  const [level, setLevel] = useState("Standard");
  const [dark, setDark] = useState(false);

  function clearText() {
    setText("");
    setResult("");
  }

  async function copyText() {
    if (!result) return;

    try {
      await navigator.clipboard.writeText(result);
      alert("Text copied!");
    } catch (error) {
      console.error(error);
      alert("Could not copy the text.");
    }
  }

  async function convertText() {
    if (!text.trim()) {
      alert("Please enter some text.");
      return;
    }

    try {
      const response = await fetch("http://localhost:8081/api/convert", {
        method: "POST",
        headers: {
          "Content-Type": "application/json",
        },
        body: JSON.stringify({
          text: text,
          level: level,
        }),
      });

      if (!response.ok) {
        throw new Error(`Backend request failed: ${response.status}`);
      }

      const convertedText = await response.text();
      setResult(convertedText);
    } catch (error) {
      console.error(error);
      alert(
        "Could not connect to the backend. Make sure Spring Boot is running on port 8081."
      );
    }
  }

  return (
    <div
      className={`min-h-screen transition-colors ${
        dark
          ? "bg-gray-950 text-white"
          : "bg-gray-100 text-gray-900"
      }`}
    >
      <div className="mx-auto max-w-6xl px-6 py-8">
        {/* Header */}
        <header className="mb-12 flex items-center justify-between">
          <h1 className="text-2xl font-bold">
            Corporate<span className="text-blue-600">Tone</span>
          </h1>

          <button
            onClick={() => setDark(!dark)}
            className="rounded-xl border border-gray-400 px-4 py-2"
          >
            {dark ? "☀️ Light Mode" : "🌙 Dark Mode"}
          </button>
        </header>

        {/* Hero */}
        <section className="mb-10 text-center">
          <h2 className="mb-4 text-4xl font-bold">
            Make every message sound professional.
          </h2>

          <p className="text-gray-500">
            Transform casual messages into polished corporate communication.
          </p>
        </section>

        {/* Conversion levels */}
        <div className="mb-8 flex justify-center gap-3">
          {["Mild", "Standard", "Extreme"].map((item) => (
            <button
              key={item}
              onClick={() => setLevel(item)}
              className={`rounded-full px-6 py-3 font-medium ${
                level === item
                  ? "bg-blue-600 text-white"
                  : "border border-gray-400"
              }`}
            >
              {item}
            </button>
          ))}
        </div>

        {/* Text areas */}
        <div className="grid gap-6 md:grid-cols-2">
          {/* Original text */}
          <section className="rounded-2xl border border-gray-300 bg-white p-6 text-gray-900 shadow-sm">
            <div className="mb-4 flex justify-between">
              <h3 className="font-semibold">Original Text</h3>

              <button
                onClick={clearText}
                className="text-sm text-red-500"
              >
                Clear
              </button>
            </div>

            <textarea
              value={text}
              onChange={(e) => setText(e.target.value)}
              placeholder="Paste your casual message here..."
              className="h-64 w-full resize-none rounded-xl border border-gray-300 p-4 outline-none focus:border-blue-500"
            />

            <p className="mt-3 text-sm text-gray-500">
              {text.length} characters
            </p>
          </section>

          {/* Converted text */}
          <section className="rounded-2xl border border-gray-300 bg-white p-6 text-gray-900 shadow-sm">
            <div className="mb-4 flex justify-between">
              <h3 className="font-semibold">Professional Text</h3>

              <button
                onClick={copyText}
                className="text-sm text-blue-600"
              >
                Copy
              </button>
            </div>

            <div className="h-64 overflow-auto rounded-xl border border-gray-300 p-4">
              {result || (
                <span className="text-gray-400">
                  Your professional text will appear here...
                </span>
              )}
            </div>

            <p className="mt-3 text-sm text-gray-500">
              {result.length} characters
            </p>
          </section>
        </div>

        {/* Convert button */}
        <div className="mt-8 text-center">
          <button
            onClick={convertText}
            className="rounded-xl bg-blue-600 px-10 py-4 font-semibold text-white hover:bg-blue-700"
          >
            Convert to Corporate Tone
          </button>
        </div>
      </div>
    </div>
  );
}

export default App;