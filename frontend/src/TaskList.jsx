
import { Link } from "react-router-dom";
import { useState,useEffect } from "react";

export default function TaskList(){

    const [tasks, setTasks]=useState([]);

    useEffect(()=>{
        fetch("http://localhost:9090/api/tasks")
        .then(res=>res.json())
        .then(data=>setTasks(data));
    },[]);

    return (

        <div>
            <h2>All Tasks</h2>

            {tasks.length==0 && <p> No Task Found</p>}

            <ul>

                {tasks.map(task=>(
                    <li key={task.id}>
                        <b>{task.title}</b> - {task.description}

                        <Link to={`/edit/${task.id}`} > Edit </Link>

                        <button onClick={() => {
                            fetch(`http://localhost:9090/api/tasks/${task.id}`, {
                            method: "DELETE"
                            }).then(() => window.location.reload());
                            }}>
                            Delete
                        </button>

                    </li>
                ))}

                

            </ul>
        </div>
    );
}
