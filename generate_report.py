import os
import subprocess

def main():
    root_dir = r"d:\PROGRAMMING\Java\Adv_OOPS"
    report_file = os.path.join(root_dir, "Report.txt")
    assignments = ["Assignment_1", "Assignment_2", "Assignment_3", "Assignment_4"]
    
    # Generic input for interactive scripts (a bunch of numbers and new lines)
    generic_input = ("1\n2\n3\n4\n5\n1\n2\n3\n4\n5\n" * 10)
    
    with open(report_file, "w", encoding="utf-8") as rf:
        rf.write("=========================================================\n")
        rf.write("      ADVANCED OOPS ASSIGNMENTS COMPREHENSIVE REPORT     \n")
        rf.write("=========================================================\n\n")

        for assignment in assignments:
            assignment_dir = os.path.join(root_dir, assignment)
            if not os.path.exists(assignment_dir):
                print(f"Skipping {assignment_dir} (not found)")
                continue
                
            rf.write("\n\n")
            rf.write("*" * 60 + "\n")
            rf.write(f"CHANGING TO: {assignment.upper().replace('_', ' ')}\n")
            rf.write("*" * 60 + "\n\n")
            
            # Sort files logically if possible
            files = sorted(os.listdir(assignment_dir))
            for f in files:
                if f.endswith(".java") or f.endswith(".py"):
                    file_path = os.path.join(assignment_dir, f)
                    
                    rf.write("-" * 50 + "\n")
                    rf.write(f"FILE CODE: {f}\n")
                    rf.write("-" * 50 + "\n")
                    
                    try:
                        with open(file_path, "r", encoding="utf-8") as code_f:
                            rf.write(code_f.read().strip() + "\n")
                    except Exception as e:
                        rf.write(f"[Error reading file: {e}]\n")
                        
                    rf.write("\n\n")
                    rf.write("-" * 50 + "\n")
                    rf.write(f"FILE OUTPUT: {f}\n")
                    rf.write("-" * 50 + "\n")
                    
                    print(f"Processing {assignment}/{f}...")
                    output_text = ""
                    try:
                        if f.endswith(".py"):
                            cmd = ["python", f]
                            result = subprocess.run(cmd, cwd=assignment_dir, input=generic_input, text=True, capture_output=True, timeout=2.5)
                            output_text = result.stdout + "\n" + result.stderr
                        elif f.endswith(".java"):
                            # Compilation phase
                            compile_result = subprocess.run(["javac", f], cwd=assignment_dir, capture_output=True, text=True, timeout=5)
                            if compile_result.returncode != 0:
                                output_text = "[Compilation Error]\n" + compile_result.stderr
                            else:
                                class_name = f[:-5]
                                run_result = subprocess.run(["java", class_name], cwd=assignment_dir, input=generic_input, text=True, capture_output=True, timeout=2.5)
                                output_text = run_result.stdout + "\n" + run_result.stderr
                    except subprocess.TimeoutExpired as e:
                        stdout_str = e.stdout.decode('utf-8', errors='ignore') if isinstance(e.stdout, bytes) else (e.stdout or "")
                        stderr_str = e.stderr.decode('utf-8', errors='ignore') if isinstance(e.stderr, bytes) else (e.stderr or "")
                        output_text = f"[Process Timed Out after 2.5s - Likely waiting for user input.]\nPARTIAL OUTPUT:\n{stdout_str}\n{stderr_str}"
                    except Exception as e:
                        output_text = f"[Execution Error: {str(e)}]\n"
                    
                    if not output_text.strip():
                        output_text = "[No Output / Blank]\n"
                        
                    rf.write(output_text.strip() + "\n\n")
    print(f"\nReport generated successfully at {report_file}")

if __name__ == '__main__':
    main()
