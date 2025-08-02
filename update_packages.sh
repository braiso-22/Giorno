#!/bin/bash

# Update mappers package
sed -i '' 's/package com.braiso_22.mappers/package com.braiso_22.giorno.mappers/g' src/main/kotlin/mappers/Task.kt
sed -i '' 's/import com.braiso_22.entities/import com.braiso_22.giorno.entities/g' src/main/kotlin/mappers/Task.kt
sed -i '' 's/import com.braiso_22.usecases/import com.braiso_22.giorno.usecases/g' src/main/kotlin/mappers/Task.kt

# Update usecases package
sed -i '' 's/package com.braiso_22.usecases/package com.braiso_22.giorno.usecases/g' src/main/kotlin/usecases/AddTask.kt
sed -i '' 's/import com.braiso_22.entities/import com.braiso_22.giorno.entities/g' src/main/kotlin/usecases/AddTask.kt
sed -i '' 's/import com.braiso_22.errors/import com.braiso_22.giorno.errors/g' src/main/kotlin/usecases/AddTask.kt
sed -i '' 's/import com.braiso_22.mappers/import com.braiso_22.giorno.mappers/g' src/main/kotlin/usecases/AddTask.kt
sed -i '' 's/import com.braiso_22.repositories/import com.braiso_22.giorno.repositories/g' src/main/kotlin/usecases/AddTask.kt