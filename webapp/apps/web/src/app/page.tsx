"use client";

import {CopilotSidebar} from "@copilotkit/react-core/v2";
import "@copilotkit/react-core/v2/styles.css";

export default function CopilotKitPage() {


  return (
      <main>
        <CopilotSidebar
            defaultOpen={true}
            width={'100vw'}
            labels={{
              modalHeaderTitle: "Master Chef",
              welcomeMessageText:
                  '👋 Hi, there! You\'re chatting with master chef.',
            }}
        />
      </main>
  );
}