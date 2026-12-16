import React from "react";
import { useState } from "react";

function FalarComIa() {

    const [prompt, setPrompt] = useState('');
    const [chatResponse, setChatResponse] = useState('');

    const askAI = async () => {

    };

  return (
    <div>
      <h2>Falar com IA</h2>
      <input
        type="text"
        value={prompt}
        onChange={(e) => setPrompt(e.target.value)}
        placeholder="Insira um prompt para IA"
      />
      <button onClick={askAI}>Ask AI</button>
      <div className="output">
        <p>{chatResponse}</p>
      </div>
    </div>  
  );
}
export default FalarComIa;