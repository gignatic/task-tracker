import { Routes,Route } from "react-router-dom";

import TaskForm from "./TaskForm";
import TaskList from "./Tasklist";
import EditTask from "./EditTask";

export default function App(){
   return (
    <div style={{ padding: "20px" }}>
      <h1>Task Tracker</h1>

      <Routes>
        <Route path="/" element={<TaskList />} />
        <Route path="/create" element={<TaskForm/>}/>
        <Route path="/edit/:id" element={<EditTask/>}/>
      </Routes>

      
      {/* <TaskForm />
      <hr />
      <TaskList /> */}
    </div>
   );
}













// import { useEffect, useState } from "react";

// function App() {
//   const [message, setMessage] = useState("");

//   useEffect(() => {
//     fetch("http://localhost:9090/api/hello")
//       .then(res => res.text())
//       .then(data => setMessage(data))
//       .catch(err => setMessage("Error: " + err));
//   }, []);

//   return (
//     <div>
//       <h1>Task Tracker</h1>
//       <h2>Backend says:</h2>
//       <p>{message}</p>
//     </div>
//   );
// }

// export default App;
