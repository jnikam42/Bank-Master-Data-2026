#!/bin/bash

# Define the config file name
config_file="common.config"

# Read config file and export variables as environment variables
while IFS='=' read -r key value; do
    export "$key"="$value"
    echo "$key"="$value"
done < "$config_file"

# Function to check if a process is running
is_running() {
    local pid_file="$1"
    local program_name="${pid_file%.pid}"
    if [ -f "$pid_file" ]; then
        local pid=$(<"$pid_file")
        if ps -p $pid > /dev/null; then
            echo "The program is running with PID: $pid"
            ps -aef | grep "$program_name.jar"
            return 0  # Program is running
        else
            echo "The program is not running."
            return 1  # Program is not running
        fi
    else
        echo "PID file not found at $pid_file. The program may not be running."
        return 1  # Program is not running
    fi
}


# Display available JAR files
echo "Available JAR files to run:"
cd "$application_base_folder" || exit
jar_files=(*.jar)
for ((i=0; i<${#jar_files[@]}; i++)); do
    echo "$(($i+1)). ${jar_files[$i]}"
done

# Read user input
read -p "Enter the number corresponding to the JAR file you want to run: " choice

# Validate user input
if ! [[ "$choice" =~ ^[0-9]+$ ]]; then
    echo "Invalid input. Please enter a number."
    exit 1
fi

if (( choice < 1 || choice > ${#jar_files[@]} )); then
    echo "Invalid choice. Please enter a valid number."
    exit 1
fi

# Confirmation prompt
read -p "Are you sure you want to run $selected_jar? (yes/no): " confirm
if [[ $confirm != "yes" ]]; then
    echo "Operation cancelled."
    exit 0
fi

selected_jar="${jar_files[$((choice-1))]}"
echo "Selected JAR: $selected_jar"
program_name="${selected_jar%.jar}"
echo "Program name : $program_name"

# Check if the selected JAR is already running
if is_running "$program_name.pid"; then
    echo "The selected JAR is already running."
else
    # Run the selected JAR
    echo "Starting $selected_jar..."
    nohup java -jar "$selected_jar" > "$program_name.out" 2>&1 &
    echo $! > "$program_name.pid"
    echo "Started $program_name"
fi

# Tail nohup output
timeout 10s tail -f "$program_name.out" &

